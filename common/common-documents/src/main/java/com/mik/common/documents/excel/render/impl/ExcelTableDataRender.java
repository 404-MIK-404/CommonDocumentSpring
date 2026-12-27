package com.mik.common.documents.excel.render.impl;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.mik.common.documents.excel.mapper.ExcelCellMapper;
import com.mik.common.documents.excel.model.column.ExcelColumnDefinition;
import com.mik.common.documents.excel.model.context.ExcelRenderContext;
import com.mik.common.documents.excel.model.enums.ExcelSectionRender;
import com.mik.common.documents.excel.model.enums.ExcelTypeTotal;
import com.mik.common.documents.excel.model.table.ExcelTableDefinition;
import com.mik.common.documents.excel.model.total.ExcelRuleTotalDefinition;
import com.mik.common.documents.excel.model.total.ExcelTableGroupTotalDefinition;
import com.mik.common.documents.excel.registry.ExcelCellMapperRegistry;
import com.mik.common.documents.excel.render.ExcelRender;
import com.mik.common.documents.excel.util.ExcelCellUtils;
import com.mik.common.documents.excel.util.ExcelRowUtils;
import com.mik.common.documents.util.DocumentColumnUtil;
import com.mik.common.documents.util.DocumentReflectionDataExtractorUtils;
import com.mik.common.documents.util.DocumentReflectionUtils;
import lombok.AllArgsConstructor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.*;

@Component
@AllArgsConstructor
public class ExcelTableDataRender implements ExcelRender {

    private final ExcelCellMapperRegistry registry;

    @Override
    public void buildRender(ExcelRenderContext context, Cell cell) {

    }

    @Override
    public void render(ExcelRenderContext context, Cell cell) {
        String command = context.getCommand();
        String key = findKey(command, 2);
        if (Objects.isNull(key) || Objects.isNull(context.getTables().get(key))) return;
        ExcelTableDefinition table = context.getTables().get(key);
        if (table.getTotalGroups().isEmpty()) {
            renderData(table, cell);
        } else {
            renderGroupData(table, cell);
        }
    }

    @Override
    public ExcelSectionRender getType() {
        return ExcelSectionRender.DATA;
    }

    private void renderGroupData(ExcelTableDefinition table, Cell cell) {
        int indexRow = cell.getRowIndex();
        int indexCell = cell.getColumnIndex();
        ExcelCellMapper<String> stringMapper = registry.get(String.class);
        List<ExcelColumnDefinition> columns = DocumentColumnUtil.getColumnDefinitions(table.getColumns());
        CellStyle style = cell.getCellStyle();
        List<JsonNode> data = table.getData();
        List<ExcelTableGroupTotalDefinition> groups = table.getTotalGroups();
        List<String> grouping = groups.stream().map(ExcelTableGroupTotalDefinition::getField).toList();
        JsonNode result = stringMapper.groupBy(data, grouping);
        renderGroup(result.properties(), columns, groups, data ,cell, style, indexCell, indexRow, grouping, 0);
    }


    private int renderGroup(Set<Map.Entry<String,JsonNode>> groups,List<ExcelColumnDefinition> columns,List<ExcelTableGroupTotalDefinition> groupTotals , List<JsonNode> nodes,Cell cell, CellStyle style ,int indexCell, int indexRow, List<String> keys, int level) {
        ExcelCellMapper<String> stringMapper = registry.get(String.class);
        for (Map.Entry<String, JsonNode> group : groups) {
            JsonNode values = group.getValue();

            List<String> subList = keys.subList(0, level + 1 );
            ExcelTableGroupTotalDefinition totalDefinition = groupTotals.get(level);
            Row rowTitleGroup = ExcelRowUtils.createRowByIndex(cell.getSheet(), indexRow);
            Cell cellTitleGroup = ExcelCellUtils.createCellByRow(rowTitleGroup, indexCell);
            String title = group.getKey();
            JsonNode groupValues = DocumentReflectionDataExtractorUtils.groupBy(nodes, subList);
            ArrayNode findValues = DocumentReflectionDataExtractorUtils.getArrayByGroupsByValue(groupValues.properties(), group.getKey());
            stringMapper.cloneStyle(cellTitleGroup, style);
            stringMapper.write(cellTitleGroup, totalDefinition.getName() + " " + title);
            int mergeStart = -1;
            for (int i = 0; i < columns.size(); i++) {
                ExcelColumnDefinition titleColumn = columns.get(i);
                int col = indexCell + i;
                if (!DocumentReflectionUtils.isNumberClass(titleColumn.getClazz())) {
                    if (mergeStart == -1) {
                        mergeStart = col;
                    }
                    continue;
                }
                ExcelCellMapper<? super Object> mapperTitle = registry.get(titleColumn.getClazz());
                ExcelTypeTotal groupTotal = totalDefinition.getRules().stream().filter(rule -> rule.getField().equalsIgnoreCase(titleColumn.getPath())).findFirst()
                        .map(ExcelRuleTotalDefinition::getType).orElse(ExcelTypeTotal.SUM);
                Cell cellTitleValueGroup = ExcelCellUtils.createCellByRow(rowTitleGroup, (indexCell + i));
                Object value = mapperTitle.invokeDecimalByTypeTotal(titleColumn, findValues, groupTotal);
                mapperTitle.cloneStyle(cellTitleValueGroup, style);
                mapperTitle.write(cellTitleValueGroup, value, titleColumn.getDataStyle());
                if (mergeStart != -1) {
                    ExcelCellUtils.merge(cell.getSheet(), style, indexRow, indexRow, mergeStart, col - 1);
                    mergeStart = -1;
                }
            }
            if (mergeStart != -1) {
                ExcelCellUtils.merge(cell.getSheet(), style, indexRow, indexRow, mergeStart, indexCell + columns.size() - 1);
            }

            indexRow++;
            if (values instanceof ArrayNode array) {
                for (JsonNode value : array) {
                    Row rowDataGroup = ExcelRowUtils.createRowByIndex(cell.getSheet(), indexRow);
                    for (int i = 0; i < columns.size(); i++) {
                        ExcelColumnDefinition columnValue = columns.get(i);
                        Cell cellDataGroup = ExcelCellUtils.createCellByRow(rowDataGroup, indexCell + i);
                        ExcelCellMapper<? super Object> mapperValue = registry.get(columnValue.getClazz());
                        Object valueFrom = mapperValue.invoke(value, columnValue.getPath());
                        mapperValue.cloneStyle(cellDataGroup, style);
                        mapperValue.write(cellDataGroup, valueFrom, columnValue.getDataStyle());
                        //mapperValue.write(cellDataGroup,valueFrom);
                    }
                    indexRow++;
                }
            } else if (values.isObject()) {
                indexRow = renderGroup(values.properties(), columns,groupTotals, nodes, cell, style, indexCell, indexRow , keys, level + 1);
            }
        }
        return indexRow;
    }




    private void renderData(ExcelTableDefinition table, Cell cell) {
        int indexColumn = cell.getColumnIndex();
        Sheet sheet = cell.getSheet();
        CellStyle style = cell.getCellStyle();
        List<ExcelColumnDefinition> columns = DocumentColumnUtil.getColumnDefinitions(table.getColumns());
        List<JsonNode> data = table.getData();
        for (int i = 0; i < data.size(); i++) {
            JsonNode value = data.get(i);
            Row row = ExcelRowUtils.createRowByIndex(sheet, i + cell.getRowIndex());
            int currentColumn = indexColumn;
            for (int j = 0; j < columns.size(); j ++) {
                ExcelColumnDefinition column = columns.get(j);
                Class<?> clazz = column.getClazz();
                if (clazz == BigDecimal.class) clazz = Number.class;
                int span =  column.getSpan();
                Cell cellValue = ExcelCellUtils.createCellByRow(row, currentColumn);
                ExcelCellMapper<? super Object> mapper = registry.get(clazz);
                Object res = mapper.invoke(value, column.getPath());
                mapper.cloneStyle(cellValue, style);
                mapper.write(cellValue,res);
                currentColumn += span + 1;
            }
        }
    }

}
