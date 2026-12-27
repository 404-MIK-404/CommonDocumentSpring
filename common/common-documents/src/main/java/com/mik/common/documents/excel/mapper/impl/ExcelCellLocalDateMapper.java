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

import java.time.LocalDate;
import java.util.Objects;

@Component
@AllArgsConstructor
public class ExcelCellLocalDateMapper extends ExcelCellMapper<LocalDate> {


    @Override
    public void write(Cell cell, LocalDate value) {
        if (ExcelCellUtils.isCellAndValueIsNull(cell, value)) return;
        cell.setCellValue(value.toString());
    }

    @Override
    public void write(Cell cell, LocalDate value, ExcelColumnStyleDefinition style) {
        if (Objects.isNull(cell)) return;
        if (Objects.nonNull(style)) {
            applyStyle(cell, cell.getCellStyle(), style);
        }
        cell.setCellValue(value.toString());
    }

    @Override
    public void write(Cell cell, LocalDate value, ExcelDataStyleDefinition style) {
        if (Objects.isNull(cell)) return;
        if (Objects.nonNull(style)) {
            applyStyle(cell, cell.getCellStyle(), style);
        }
        cell.setCellValue(value.toString());
    }

    @Override
    public void write(Cell cell, LocalDate value, ExcelTotalStyleDefinition style) {
        if (Objects.isNull(cell)) return;
        if (Objects.nonNull(style)) {
            applyStyle(cell, cell.getCellStyle(), style);
        }
        cell.setCellValue(value.toString());
    }

    @Override
    public LocalDate read(Cell cell) {
        return cell.getLocalDateTimeCellValue().toLocalDate();
    }


    @Override
    public Class<LocalDate> getTypeMapper() {
        return LocalDate.class;
    }

    @Override
    public LocalDate extract(JsonNode value) {
        return null;
    }


}
