package com.mik.common.documents.excel.mapper;

import com.mik.common.documents.excel.ExcelJsonDataExtraction;
import com.mik.common.documents.excel.model.column.style.ExcelColumnStyleDefinition;
import com.mik.common.documents.excel.model.column.style.ExcelDataStyleDefinition;
import com.mik.common.documents.excel.model.column.style.ExcelTotalStyleDefinition;
import com.mik.common.documents.excel.model.style.ExcelCellColorDefinition;
import com.mik.common.documents.excel.model.style.ExcelCellFormatDefinition;
import com.mik.common.documents.excel.model.style.ExcelCellStyleDefinition;
import com.mik.common.documents.excel.util.ExcelCellStyleUtils;
import com.mik.common.documents.util.DocumentReflectionUtils;
import org.apache.commons.codec.DecoderException;
import org.apache.poi.ss.usermodel.*;

import java.util.Objects;

public abstract class ExcelCellMapper<T> extends ExcelJsonDataExtraction<T> {

    public CellStyle cloneStyle(Cell cell, CellStyle style) {
        Workbook workbook = cell.getSheet().getWorkbook();
        CellStyle newStyle = workbook.createCellStyle();
        newStyle.cloneStyleFrom(style);
        cell.setCellStyle(newStyle);
        return newStyle;
    }

    public abstract void write(Cell cell, T value);

    public abstract void write(Cell cell, T value, ExcelColumnStyleDefinition style);

    public abstract void write(Cell cell, T value, ExcelDataStyleDefinition style);

    public abstract void write(Cell cell, T value, ExcelTotalStyleDefinition style);

    public abstract T read(Cell cell);

    public abstract Class<T> getTypeMapper();


    protected void applyStyle(Cell cell, CellStyle cellStyle, ExcelColumnStyleDefinition style) {
        try {
            if (Objects.isNull(cellStyle) || Objects.isNull(cell)) return;
            cellStyle = cloneStyle(cell, cellStyle);
            Workbook workbook = cell.getSheet().getWorkbook();
            if (Objects.nonNull(style.getStyle())) {
                ExcelCellStyleDefinition cellStyleDefinition = style.getStyle();
                Sheet sheet = cell.getSheet();
                int indexCell = cell.getColumnIndex();
                ExcelCellStyleUtils.setHorizontalAlignment(cellStyle, cellStyleDefinition.getHorizontal());
                ExcelCellStyleUtils.setWrapText(cellStyle,cellStyleDefinition.getWrap());
                ExcelCellStyleUtils.setBoldText(cell, cellStyleDefinition.getBold());
                ExcelCellStyleUtils.setWidth(sheet,indexCell, style.getWidth());
            }
            applyColor(workbook, cellStyle, style.getColor());
        } catch (RuntimeException | DecoderException ignored) {}
    }

    protected void applyStyle(Cell cell, CellStyle cellStyle, ExcelDataStyleDefinition style) {
        try {
            if (Objects.isNull(cellStyle) || Objects.isNull(cell)) return;
            cellStyle = cloneStyle(cell, cellStyle);
            Workbook workbook = cell.getSheet().getWorkbook();
            if (Objects.nonNull(style.getStyle())) {
                ExcelCellStyleDefinition cellStyleDefinition = style.getStyle();
                ExcelCellStyleUtils.setHorizontalAlignment(cellStyle, cellStyleDefinition.getHorizontal());
                ExcelCellStyleUtils.setWrapText(cellStyle,cellStyleDefinition.getWrap());
                ExcelCellStyleUtils.setBoldText(cell, cellStyleDefinition.getBold());
            }
            applyFormat(cell, cellStyle, style.getFormat());
            applyColor(workbook, cellStyle, style.getColor());
        } catch (RuntimeException | DecoderException ignored) {}
    }

    protected void applyStyle(Cell cell, CellStyle cellStyle, ExcelTotalStyleDefinition style) {
        try {
            if (Objects.isNull(cellStyle) || Objects.isNull(cell)) return;
            cellStyle = cloneStyle(cell, cellStyle);
            Workbook workbook = cell.getSheet().getWorkbook();
            if (Objects.nonNull(style.getStyle())) {
                ExcelCellStyleDefinition cellStyleDefinition = style.getStyle();
                ExcelCellStyleUtils.setHorizontalAlignment(cellStyle, cellStyleDefinition.getHorizontal());
                ExcelCellStyleUtils.setWrapText(cellStyle,cellStyleDefinition.getWrap());
                ExcelCellStyleUtils.setBoldText(cell, cellStyleDefinition.getBold());
            }
            applyFormat(cell, cellStyle, style.getFormat());
            applyColor(workbook, cellStyle, style.getColor());
        } catch (RuntimeException | DecoderException ignored) {}
    }

    private void applyFormat(Cell cell,CellStyle style,ExcelCellFormatDefinition format) {
        if (Objects.isNull(cell) || Objects.isNull(format) || !DocumentReflectionUtils.isNumberClass(getTypeMapper())) return;
        ExcelCellStyleUtils.setCellFormat(cell, style, format.getFormat());
    }

    private void applyColor(Workbook workbook,CellStyle style, ExcelCellColorDefinition color) throws DecoderException {
        if (Objects.isNull(color)) return;
        ExcelCellStyleUtils.setBackgroundColor(workbook,color.getColor(),style);
    }


}
