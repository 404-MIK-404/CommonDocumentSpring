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
public class ExcelCellBooleanMapper extends ExcelCellMapper<Boolean> {

    @Override
    public void write(Cell cell, Boolean value) {
        if (ExcelCellUtils.isCellAndValueIsNull(cell, value)) return;
        cell.setCellValue(value);
    }

    @Override
    public void write(Cell cell, Boolean value, ExcelColumnStyleDefinition style) {
        if (Objects.isNull(cell)) return;
        if (Objects.nonNull(style)) {
            applyStyle(cell, cell.getCellStyle(), style);
        }
        cell.setCellValue(value);
    }

    @Override
    public void write(Cell cell, Boolean value, ExcelDataStyleDefinition style) {
        if (Objects.isNull(cell)) return;
        if (Objects.nonNull(style)) {
            applyStyle(cell, cell.getCellStyle(), style);
        }
        cell.setCellValue(value);
    }

    @Override
    public void write(Cell cell, Boolean value, ExcelTotalStyleDefinition style) {
        if (Objects.isNull(cell)) return;
        if (Objects.nonNull(style)) {
            applyStyle(cell, cell.getCellStyle(), style);
        }
        cell.setCellValue(value);
    }


    @Override
    public Boolean read(Cell cell) {
        return cell.getBooleanCellValue();
    }

    @Override
    public Class<Boolean> getTypeMapper() {
        return Boolean.class;
    }

    @Override
    protected Boolean extract(JsonNode value) {
        return value != null && !value.isNull()
                && value.booleanValue();
    }
}
