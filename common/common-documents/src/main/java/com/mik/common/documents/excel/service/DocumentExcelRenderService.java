package com.mik.common.documents.excel.service;


import com.mik.common.documents.excel.model.context.ExcelRenderContext;
import com.mik.common.documents.excel.model.render.RenderContext;
import com.mik.common.documents.excel.registry.ExcelRendererTemplateRegistry;
import com.mik.common.documents.excel.render.ExcelRender;
import com.mik.common.documents.excel.util.ExcelCellUtils;
import com.mik.common.documents.excel.util.ExcelRowUtils;
import com.mik.common.documents.export.ExcelTemplateSyntax;
import com.mik.common.documents.util.DocumentReflectionUtils;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.*;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Slf4j
@Service
@AllArgsConstructor
public class DocumentExcelRenderService {

    private final Pattern pattern = Pattern.compile(ExcelTemplateSyntax.TOKEN_PATTERN);

    private final ExcelRendererTemplateRegistry registry;

    public void buildRender(Sheet sheet,RenderContext context) {
        List<Row> rows = context.rows();
        for (int i = rows.size() - 1; i >= 0; i--) {
            Row row = rows.get(i);
            List<Cell> cells = DocumentReflectionUtils.stream(row.iterator()).toList();
            for (Cell cell : cells) {
                buildCellRender(context,cell);
            }
        }
        List<Row> rowsRender = DocumentReflectionUtils.stream(sheet).toList();
        for (Row row : rowsRender) {
            List<Cell> cells = DocumentReflectionUtils.stream(row.iterator()).toList();
            for (Cell cell : cells) {
                render(context,cell);
            }
        }

    }

    /**
     * Первая стадия: планирование
     * @param context
     * @param cell
     */
    public void buildCellRender(RenderContext context, Cell cell) {
        String value = ExcelCellUtils.getCellValue(cell);
        Matcher matcher = pattern.matcher(value);
        while (matcher.find()) {
            String command = matcher.group();
            ExcelRender render = registry.findRenderByKey(command);
            if (Objects.isNull(render)) continue;
            ExcelRenderContext context1 = new ExcelRenderContext(context.properties(), context.tables(), cell.getCellStyle(), command);
            render.buildRender(context1, cell);
        }
    }

    /**
     * 2 стадия: рендер отчёта
     */
    public void render(RenderContext context, Cell cell) {
        String value = ExcelCellUtils.getCellValue(cell);
        Matcher matcher = pattern.matcher(value);
        while (matcher.find()) {
            String command = matcher.group();
            ExcelRender render = registry.findRenderByKey(command);
            if (Objects.isNull(render)) continue;
            ExcelRenderContext context1 = new ExcelRenderContext(context.properties(), context.tables(), cell.getCellStyle(), command);
            render.render(context1, cell);
        }
    }

    private void replaceAll(StringBuilder value, String from, String to) {
        if (Objects.isNull(value) || from.isEmpty()) return;
        int index = 0;
        while ((index = value.indexOf(from, index)) != -1) {
            value.replace(index, index + from.length(), to);
            index += to.length();
        }
    }

    private Cell update(Cell cell) {
        Sheet sheet = cell.getSheet();
        int rowIndex = cell.getRowIndex();
        int columnIndex = cell.getColumnIndex();
        CellStyle style = findActualStyle(sheet, rowIndex, columnIndex);

        Row row = ExcelRowUtils.createRowByIndex(sheet, rowIndex);
        Cell newCell = ExcelCellUtils.createCellByRow(row, columnIndex);
        if (style != null) {
            newCell.setCellStyle(style);
        }
        return newCell;
    }

    private CellStyle findActualStyle(Sheet sheet, int rowIndex, int columnIndex) {
        Row row = sheet.getRow(rowIndex);
        if (row != null) {
            Cell actual = row.getCell(columnIndex);
            if (actual != null) {
                return actual.getCellStyle();
            }
            if (row.getRowStyle() != null) {
                return row.getRowStyle();
            }
        }
        return sheet.getColumnStyle(columnIndex);
    }

}
