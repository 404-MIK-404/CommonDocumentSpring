package com.mik.common.documents.excel.mapper.impl;

import com.fasterxml.jackson.databind.JsonNode;
import com.mik.common.documents.excel.mapper.ExcelCellMapper;
import com.mik.common.documents.excel.model.column.style.ExcelColumnStyleDefinition;
import com.mik.common.documents.excel.model.column.style.ExcelDataStyleDefinition;
import com.mik.common.documents.excel.model.column.style.ExcelTotalStyleDefinition;
import com.mik.common.documents.excel.util.ExcelCellUtils;
import lombok.AllArgsConstructor;
import org.apache.poi.ss.usermodel.Cell;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Будет в будущем удалён, замените type на Number.class
 */
@Component
@AllArgsConstructor
public class ExcelCellBigDecimalMapper extends ExcelCellMapper<BigDecimal> {

    @Override
    public void write(Cell cell, BigDecimal value) {
        if (ExcelCellUtils.isCellAndValueIsNull(cell, value)) return;
        cell.setCellValue(value.doubleValue());
    }

    @Override
    public void write(Cell cell, BigDecimal value, ExcelColumnStyleDefinition style) {
        if (Objects.isNull(cell)) return;
        if (Objects.nonNull(style)) {
            applyStyle(cell, cell.getCellStyle(), style);
        }
        cell.setCellValue(value.doubleValue());
    }

    @Override
    public void write(Cell cell, BigDecimal value, ExcelDataStyleDefinition style) {
        if (Objects.isNull(cell)) return;
        if (Objects.nonNull(style)) {
            applyStyle(cell, cell.getCellStyle(), style);
        }
        cell.setCellValue(value.doubleValue());
    }

    @Override
    public void write(Cell cell, BigDecimal value, ExcelTotalStyleDefinition style) {
        if (Objects.isNull(cell)) return;
        if (Objects.nonNull(style)) {
            applyStyle(cell, cell.getCellStyle(), style);
        }
        cell.setCellValue(value.doubleValue());
    }

    @Override
    public BigDecimal read(Cell cell) {
        return new BigDecimal(cell.getStringCellValue());
    }

    @Override
    public Class<BigDecimal> getTypeMapper() {
        return BigDecimal.class;
    }

    @Override
    protected BigDecimal extract(JsonNode value) {
        return value != null && !value.isNull()
                ? value.decimalValue()
                : BigDecimal.ZERO;
    }
}
