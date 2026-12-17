package com.mik.common.documents.excel.mapper.impl;

import com.fasterxml.jackson.databind.JsonNode;
import com.mik.common.documents.excel.mapper.ExcelCellMapper;
import com.mik.common.documents.excel.model.column.ExcelColumnDefinition;
import lombok.AllArgsConstructor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class ExcelCellBooleanMapper extends ExcelCellMapper<Boolean> {

    @Override
    public void writeToCell(Cell cell, Boolean value, ExcelColumnDefinition column) {
        /*
        if (Objects.isNull(cell)) return;
        cell.setCellValue(value);
        Workbook workbook = cell.getSheet().getWorkbook();
        CellStyle style = cell.getCellStyle();
        CellStyle newStyle = workbook.createCellStyle();
        newStyle.cloneStyleFrom(style);
        if (!Objects.isNull(column)) {
            try {
                if (!Objects.isNull(column.getStyleColumn())) {
                    ExcelCellStyleUtils.applyConfigStyle(workbook,cell,newStyle, column.getStyleColumn());
                }
                if (!Objects.isNull(column.getStyleData())) {
                    ExcelCellStyleUtils.applyConfigStyle(workbook,cell,newStyle,column.getStyleData());
                }
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
        cell.setCellStyle(newStyle);

         */
    }

    @Override
    public void writeToCell(Cell cell, Boolean value, ExcelColumnDefinition column, CellStyle baseStyle) {
        /*
        if (ExcelCellUtils.isCellAndValueIsNull(cell, value)) return;

        cell.setCellValue(value);
        Workbook workbook = cell.getSheet().getWorkbook();
        CellStyle newStyle = workbook.createCellStyle();
        newStyle.cloneStyleFrom(baseStyle);

        if (column != null) {
            try {
                if (!Objects.isNull(column.getStyleColumn())) {
                    ExcelCellStyleUtils.applyConfigStyle(workbook,cell,newStyle, column.getStyleColumn());
                }
                if (!Objects.isNull(column.getStyleData())) {
                    ExcelCellStyleUtils.applyConfigStyle(workbook,cell,newStyle,column.getStyleData());
                }
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
        cell.setCellStyle(newStyle);

         */
    }

    @Override
    public void writeToCell(Cell cell, Boolean value) {
        //cell.setCellValue(value);
    }

    @Override
    public Boolean readFromCell(Cell cell) {
        return cell.getBooleanCellValue();
    }

    @Override
    public Class<Boolean> getTypeMapper() {
        return Boolean.class;
    }

    @Override
    public Boolean extract(JsonNode value) {
        return value != null && !value.isNull()
                && value.booleanValue();
    }
}
