package com.mik.common.documents.excel.render.impl;

import com.fasterxml.jackson.databind.JsonNode;
import com.mik.common.documents.excel.mapper.ExcelCellMapper;
import com.mik.common.documents.excel.mapper.ExcelExportCellMapper;
import com.mik.common.documents.excel.model.column.ExcelColumnDefinition;
import com.mik.common.documents.excel.model.context.ExcelRenderContext;
import com.mik.common.documents.excel.model.enums.ExcelSectionRender;
import com.mik.common.documents.excel.model.enums.ExcelTypeTotal;
import com.mik.common.documents.excel.model.table.ExcelTableDefinition;
import com.mik.common.documents.excel.model.total.ExcelTableTotalDefinition;
import com.mik.common.documents.excel.registry.ExcelCellMapperRegistry;
import com.mik.common.documents.excel.render.ExcelRender;
import com.mik.common.documents.excel.util.ExcelCellUtils;
import com.mik.common.documents.util.DocumentColumnUtil;
import com.mik.common.documents.util.DocumentReflectionDataExtractorUtils;
import lombok.AllArgsConstructor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;

@Component
@AllArgsConstructor
public class ExcelTableTotalRender implements ExcelRender {

    private final ExcelCellMapperRegistry registry;

    @Override
    public void render(ExcelRenderContext context, Cell cell) {
        String command = context.getCommand();
        String key = findKey(command, 2);
        if (Objects.isNull(key) || Objects.isNull(context.getTables().get(key))) return;
        ExcelTableDefinition table = context.getTables().get(key);
        renderTableTotalTitle(table, cell);
        renderTableTotalValue(table,cell);
        /*
        int totalColspan = context.getTable().getTotalColspan();
        Row row = cell.getRow();
        RenderContext renderContext = new RenderContext(
                context.getTable(),
                cell.getColumnIndex() + totalColspan,
                row.getRowNum(),
                cell.getSheet(),
                cell,
                row
        );
        CellStyle cellStyle = ExcelCellStyleUtils.createCellStyle(cell);

        renderTitle(renderContext, cellStyle);
        renderValues(renderContext, cellStyle);

         */
    }

    @Override
    public ExcelSectionRender getType() {
        return ExcelSectionRender.TOTAL;
    }

    private void renderTableTotalTitle(ExcelTableDefinition table, Cell cell) {
        ExcelCellMapper<String> mapper = registry.get(String.class);
        ExcelTableTotalDefinition totalDefinition = table.getTotal();
        int totalspan = table.getTotal().getTotalspan();
        mapper.writeToCell(cell,totalDefinition.getName());
        if (totalspan != 0) {
            int indexRow = cell.getRowIndex();
            int indexCell = cell.getColumnIndex();
            Sheet sheet = cell.getSheet();
            ExcelCellUtils.merge(sheet, indexRow, indexRow, indexCell, (indexCell + totalspan) - 1  );
        }
    }

    private void renderTableTotalValue(ExcelTableDefinition table, Cell cell) {
        List<JsonNode> data = table.getData();
        List<ExcelColumnDefinition> columns = DocumentColumnUtil.getColumnDefinitions(table.getColumns());
        int indexCell = cell.getColumnIndex();
        for (ExcelColumnDefinition column : columns) {
            ExcelTypeTotal totalType = column.getTotal();
            if (totalType == null || totalType == ExcelTypeTotal.NONE) continue;
            Class<?> totalClazzType = totalType.getClazzType();
            Cell total = ExcelCellUtils.createCellByRow(cell.getRow(), indexCell);
            ExcelCellMapper<? super Object> mapper = registry.get(totalClazzType);
            Object value = mapper.invokeDecimalByTypeTotal(column, data, totalType);
            mapper.writeToCell(total, value);
            indexCell++;
        }
    }


    /*
    private void renderTitle(RenderContext context, CellStyle cellStyle) {
        Cell cell = context.cell();
        int totalColspan = context.table().getTotalColspan();
        ExcelExportCellMapper<String> titleMapper = cellMapperRegistry.get(String.class);
        titleMapper.writeToCell(cell,"ИТОГИ", null);
        if (totalColspan != 0) {
            int indexRow = context.indexRow();
            ExcelCellUtils.merge(cellStyle,context.sheet(),indexRow,indexRow,cell.getColumnIndex(),context.indexColumn() - 1,null);
        }
    }

    private void renderValues(RenderContext context, CellStyle cellStyle) {
        List<JsonNode> data = context.table().getData();
        List<ExcelColumnDefinition> columns = ExcelColumnDefinitionUtils.getColumnDefinitions(context.table().getColumns());
        int indexColumn = context.indexColumn();
        for (ExcelColumnDefinition column : columns) {
            ExcelTotalBindingType totalBindingType = column.getTotalBindingType();
            if (totalBindingType != ExcelTotalBindingType.NONE) {
                renderValue(context,data,cellStyle,column,indexColumn,totalBindingType);
                indexColumn++;
            }
        }
    }

    private void renderValue(RenderContext context,List<JsonNode> data, CellStyle cellStyle, ExcelColumnDefinition column,int indexColumn, ExcelTotalBindingType totalBindingType) {
        Object value = convertDataToValue(column,data,totalBindingType);
        Cell cellTotal = ExcelCellUtils.createCellByRow(context.row(), indexColumn);
        ExcelExportCellMapper mapper = cellMapperRegistry.get(totalBindingType.getClazzType());
        mapper.writeToCell(cellTotal,value,column);
        ExcelCellStyleUtils.addCellStyle(cellTotal,cellStyle);
    }






    private Object convertDataToValue( ExcelColumnDefinition column,List<JsonNode> data,ExcelTypeTotal totalBindingType) {
        Class<?> typeValue = column.getClazz();
        return data.stream().map(vl-> DocumentReflectionDataExtractorUtils.<BigDecimal>invokeData(vl, typeValue, column.getPath()))
                .collect(totalBindingType.getCollector());
    }

     */

}
