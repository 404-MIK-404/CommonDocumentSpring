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

import java.util.Objects;

@Component
@AllArgsConstructor
public class ExcelCellNumericMapper extends ExcelCellMapper<Number> {



    @Override
    public void write(Cell cell, Number value) {
        if (ExcelCellUtils.isCellAndValueIsNull(cell, value)) return;
        cell.setCellValue(value.doubleValue());
    }

    @Override
    public void write(Cell cell, Number value, ExcelColumnStyleDefinition style) {
        if (Objects.isNull(cell)) return;
        if (Objects.nonNull(style)) {
            applyStyle(cell, cell.getCellStyle(), style);
        }
        cell.setCellValue(value.doubleValue());
    }

    @Override
    public void write(Cell cell, Number value, ExcelDataStyleDefinition style) {
        if (Objects.isNull(cell)) return;
        if (Objects.nonNull(style)) {
            applyStyle(cell, cell.getCellStyle(), style);
        }
        cell.setCellValue(value.doubleValue());
    }

    @Override
    public void write(Cell cell, Number value, ExcelTotalStyleDefinition style) {
        if (Objects.isNull(cell)) return;
        if (Objects.nonNull(style)) {
            applyStyle(cell, cell.getCellStyle(), style);
        }
        cell.setCellValue(value.doubleValue());
    }

    @Override
    public Number read(Cell cell) {
        return cell.getNumericCellValue();
    }


    @Override
    public Class<Number> getTypeMapper() {
        return Number.class;
    }

    @Override
    protected Number extract(JsonNode value) {
        return value != null && !value.isNull()
                ? value.decimalValue()
                : 0;
    }
}
