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
public class ExcelCellStringMapper extends ExcelCellMapper<String> {


    @Override
    public void write(Cell cell, String value) {
        if (ExcelCellUtils.isCellAndValueIsNull(cell, value)) return;
        cell.setCellValue(value);
    }

    @Override
    public void write(Cell cell, String value, ExcelColumnStyleDefinition style) {
        if (Objects.isNull(cell)) return;
        if (Objects.nonNull(style)) {
            applyStyle(cell, cell.getCellStyle(), style);
        }
        cell.setCellValue(value);
    }

    @Override
    public void write(Cell cell, String value, ExcelDataStyleDefinition style) {
        if (Objects.isNull(cell)) return;
        if (Objects.nonNull(style)) {
            applyStyle(cell, cell.getCellStyle(), style);
        }
        cell.setCellValue(value);
    }

    @Override
    public void write(Cell cell, String value, ExcelTotalStyleDefinition style) {
        if (Objects.isNull(cell)) return;
        if (Objects.nonNull(style)) {
            applyStyle(cell, cell.getCellStyle(), style);
        }
        cell.setCellValue(value);
    }

    @Override
    public String read(Cell cell) {
        return cell.getStringCellValue();
    }


    @Override
    public Class<String> getTypeMapper() {
        return String.class;
    }

    @Override
    protected String extract(JsonNode value) {
        return value != null && !value.isNull()
                ? value.textValue()
                : "";
    }
}
