package com.mik.common.documents.excel.util;

import lombok.experimental.UtilityClass;
import org.apache.commons.codec.DecoderException;
import org.apache.commons.codec.binary.Hex;
import org.apache.poi.hssf.usermodel.HSSFPalette;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.util.CellUtil;
import org.apache.poi.xssf.usermodel.XSSFColor;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

@UtilityClass
public final class ExcelCellStyleUtils {

    public CellStyle createCellStyle(Cell cell) {
        CellStyle cellStyle = cell.getCellStyle();
        if (cellStyle == null) {
            cellStyle = cell.getSheet().getWorkbook().createCellStyle();
        } else {
            cellStyle.cloneStyleFrom(cell.getCellStyle());
        }
        return cellStyle;
    }

    public void setDecimalStyle(CellStyle style, Cell cell, boolean isDecimal) {
        DataFormat dataFormat = cell.getSheet()
                                    .getWorkbook()
                                    .createDataFormat();
        String format = isDecimal ? "0.00" : "0";
        short styleFormat = dataFormat.getFormat(format);
        style.setDataFormat(styleFormat);
    }

    public void setCellFormat(Cell cell, CellStyle style, String format) {
        DataFormat dataFormat = cell.getSheet().getWorkbook().createDataFormat();
        short styleFormat = dataFormat.getFormat(format);
        style.setDataFormat(styleFormat);
    }

    public void addCellStyle(Cell cell, CellStyle cellStyle) {
        cell.setCellStyle(cellStyle);
    }

    public void setHorizontalAlignment(CellStyle style, HorizontalAlignment alignment) {
        if (style == null || alignment == null) return;
        style.setAlignment(alignment);
    }

    public void setVerticalAlignment(CellStyle style, VerticalAlignment alignment) {
        if (style == null || alignment == null) return;
        style.setVerticalAlignment(alignment);
    }

    public void setWrapText(CellStyle style, Boolean wrapText) {
        if (style == null || wrapText == null) return;
        style.setWrapText(wrapText);
    }

    public void setBoldText(Cell cell, boolean bold) {
        Workbook workbook = cell.getSheet().getWorkbook();
        Font source = workbook.getFontAt(cell.getCellStyle().getFontIndex());
        if (source.getBold() == bold) {
            return;
        }

        Font font = workbook.findFont(bold, source.getColor(), source.getFontHeight(),
                source.getFontName(), source.getItalic(), source.getStrikeout(),
                source.getTypeOffset(), source.getUnderline());

        if (font == null) {
            font = workbook.createFont();
            font.setBold(bold);
            font.setColor(source.getColor());
            font.setFontHeight(source.getFontHeight());
            font.setFontName(source.getFontName());
            font.setItalic(source.getItalic());
            font.setStrikeout(source.getStrikeout());
            font.setTypeOffset(source.getTypeOffset());
            font.setUnderline(source.getUnderline());
            font.setCharSet(source.getCharSet());
        }

        CellUtil.setFont(cell, font);
    }

    public void setHeight(Row row, float height) {
        if (height <= 0) return;
        row.setHeightInPoints(height);
    }

    public void setWidth(Sheet sheet, int indexColumn ,float width) {
        if (width <= 0) return;
        int width256 = Math.round(width * 256);
        width256 = Math.max(0, Math.min(width256, 255 * 256));
        sheet.setColumnWidth(indexColumn, width256);
    }

    public void setBackgroundColor(Workbook workbook,String hex, CellStyle style) throws DecoderException {
        if (workbook == null || hex == null || hex.isEmpty() || style == null) return;
        byte[] rgb = Hex.decodeHex(hex.replace("#", ""));
        if (workbook instanceof XSSFWorkbook xssfWorkbook) {
            setBackgroundColor(xssfWorkbook,style,rgb);
        } else if (workbook instanceof HSSFWorkbook hssfWorkbook) {
            setBackgroundColor(hssfWorkbook,rgb,style);
        }
    }


    public void setBackgroundColor(XSSFWorkbook workbook, CellStyle style, byte[] rgb) {
        if (workbook == null || style == null || rgb == null) return;
        XSSFColor customColor = new XSSFColor(rgb, workbook.getStylesSource().getIndexedColors());
        style.setFillForegroundColor(customColor);
        style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
    }

    public void setBackgroundColor(HSSFWorkbook workbook, byte[] rgb, CellStyle style) {
        if (workbook == null || style == null || rgb == null) return;
        HSSFPalette palette = workbook.getCustomPalette();
        HSSFColor color = palette.findColor(
                rgb[0],
                rgb[1],
                rgb[2]
        );
        if (color == null) return;
        style.setFillForegroundColor(color.getIndex());
        style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
    }





}
