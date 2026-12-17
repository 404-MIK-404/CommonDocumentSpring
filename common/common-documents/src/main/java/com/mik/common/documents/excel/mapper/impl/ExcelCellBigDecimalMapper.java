package com.mik.common.documents.excel.mapper.impl;

import com.fasterxml.jackson.databind.JsonNode;
import com.mik.common.documents.excel.ExcelJsonDataExtraction;
import com.mik.common.documents.excel.mapper.ExcelCellMapper;
import com.mik.common.documents.excel.mapper.ExcelExportCellMapper;
import com.mik.common.documents.excel.model.column.ExcelColumnDefinition;
import lombok.AllArgsConstructor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

/**
 * Будет в будущем удалён, замените type на Number.class
 */
@Component
@AllArgsConstructor
public class ExcelCellBigDecimalMapper extends ExcelCellMapper<BigDecimal> {

    @Override
    public void writeToCell(Cell cell, BigDecimal value, ExcelColumnDefinition column) {
        /*
        if (Objects.isNull(cell) || Objects.isNull(column) || !DocumentReflectionUtils.isNumberClass(value.getClass())) return;
        Workbook workbook = cell.getSheet().getWorkbook();
        boolean isDecimal = column.isDecimal();
        if (DocumentReflectionUtils.isIntegralNumberClass(column.getType())) {
            cell.setCellValue(value.longValue());
        } else {
            var res = isDecimal ? value.doubleValue() : value.longValue();
            cell.setCellValue(res);
        }
        CellStyle style = cell.getCellStyle();
        CellStyle newStyle = workbook.createCellStyle();
        newStyle.cloneStyleFrom(style);
        ExcelCellStyleUtils.setDecimalStyle(newStyle,cell,isDecimal);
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
        cell.setCellStyle(newStyle);

         */
    }

    @Override
    public void writeToCell(Cell cell, BigDecimal value, ExcelColumnDefinition column, CellStyle baseStyle) {
        /*
        if (Objects.isNull(cell) || Objects.isNull(column) || !DocumentReflectionUtils.isNumberClass(value.getClass())) return;
        Workbook workbook = cell.getSheet().getWorkbook();
        boolean isDecimal = column.isDecimal();
        if (DocumentReflectionUtils.isIntegralNumberClass(value.getClass())) {
            cell.setCellValue(value.longValue());
        } else {
            var res = isDecimal ? value.doubleValue() : value.longValue();
            cell.setCellValue(res);
        }
        CellStyle newStyle = workbook.createCellStyle();
        newStyle.cloneStyleFrom(baseStyle);
        ExcelCellStyleUtils.setDecimalStyle(newStyle,cell,isDecimal);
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
        cell.setCellStyle(newStyle);

         */
    }

    @Override
    public void writeToCell(Cell cell, BigDecimal value) {
        /*
        if (ExcelCellUtils.isCellAndValueIsNull(cell, value)) return;
        cell.setCellValue(value.toString());

         */
    }

    @Override
    public BigDecimal readFromCell(Cell cell) {
        return new BigDecimal(cell.getStringCellValue());
    }

    @Override
    public Class<BigDecimal> getTypeMapper() {
        return BigDecimal.class;
    }

    @Override
    public BigDecimal extract(JsonNode value) {
        return value != null && !value.isNull()
                ? value.decimalValue()
                : BigDecimal.ZERO;
    }
}
