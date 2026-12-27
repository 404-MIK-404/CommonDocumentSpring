package com.mik.common.documents.excel.render.impl;

import com.fasterxml.jackson.databind.JsonNode;
import com.mik.common.documents.excel.mapper.ExcelCellMapper;
import com.mik.common.documents.excel.model.column.ExcelColumnDefinition;
import com.mik.common.documents.excel.model.column.ExcelColumnTotalDefinition;
import com.mik.common.documents.excel.model.context.ExcelRenderContext;
import com.mik.common.documents.excel.model.enums.ExcelSectionRender;
import com.mik.common.documents.excel.model.enums.ExcelTypeTotal;
import com.mik.common.documents.excel.model.table.ExcelTableDefinition;
import com.mik.common.documents.excel.model.total.ExcelTableTotalDefinition;
import com.mik.common.documents.excel.registry.ExcelCellMapperRegistry;
import com.mik.common.documents.excel.render.ExcelRender;
import com.mik.common.documents.excel.util.ExcelCellUtils;
import com.mik.common.documents.util.DocumentColumnUtil;
import lombok.AllArgsConstructor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Objects;

@Component
@AllArgsConstructor
public class ExcelTableTotalRender implements ExcelRender {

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
        renderTableTotalTitle(table, cell);
        renderTableTotalValue(table, cell);
    }

    @Override
    public ExcelSectionRender getType() {
        return ExcelSectionRender.TOTAL;
    }

    private void renderTableTotalTitle(ExcelTableDefinition table, Cell cell) {
        ExcelCellMapper<String> mapper = registry.get(String.class);
        ExcelTableTotalDefinition totalDefinition = table.getTotal();
        int totalspan = table.getTotal().getTotalspan();
        mapper.write(cell,totalDefinition.getName());
        if (totalspan != 0) {
            int indexRow = cell.getRowIndex();
            int indexCell = cell.getColumnIndex();
            Sheet sheet = cell.getSheet();
            ExcelCellUtils.merge(sheet, indexRow, indexRow, indexCell, (indexCell + totalspan));
        }
    }

    private void renderTableTotalValue(ExcelTableDefinition table, Cell cell) {
        List<JsonNode> data = table.getData();
        List<ExcelColumnDefinition> columns = DocumentColumnUtil.getColumnDefinitions(table.getColumns());
        int totalspan = table.getTotal().getTotalspan();
        int indexCell = cell.getColumnIndex() + totalspan - 1;
        CellStyle templateStyle = cell.getCellStyle();
        Row row = cell.getRow();
        for (int i = 0; i < columns.size(); i++) {
            ExcelColumnDefinition column = columns.get(i);
            ExcelColumnTotalDefinition totalDefinition = column.getTotal();
            ExcelTypeTotal totalType = totalDefinition.getTotal();
            if (totalType == null || totalType == ExcelTypeTotal.NONE) continue;
            Cell total = ExcelCellUtils.createCellByRow(row, (indexCell + i));
            ExcelCellMapper<? super Object> mapper = registry.get(column.getClazz());
            Object value = mapper.invokeDecimalByTypeTotal(column, data, totalType);
            mapper.cloneStyle(total, templateStyle);
            mapper.write(total, value, totalDefinition.getStyle());
        }
    }

}
