package com.mik.common.documents.excel.render.impl;

import com.mik.common.documents.excel.mapper.impl.ExcelCellStringMapper;
import com.mik.common.documents.excel.model.column.ExcelColumnDefinition;
import com.mik.common.documents.excel.model.context.ExcelRenderContext;
import com.mik.common.documents.excel.model.enums.ExcelSectionRender;
import com.mik.common.documents.excel.model.render.ColumnRenderContext;
import com.mik.common.documents.excel.model.table.ExcelTableDefinition;
import com.mik.common.documents.excel.render.ExcelRender;
import com.mik.common.documents.excel.util.ExcelCellUtils;
import com.mik.common.documents.excel.util.ExcelRowUtils;
import com.mik.common.documents.util.DocumentColumnUtil;
import lombok.AllArgsConstructor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.springframework.stereotype.Component;

import java.util.*;

@Component
@AllArgsConstructor
public class ExcelTableColumnRender implements ExcelRender {

    private final ExcelCellStringMapper mapper;

    @Override
    public void buildRender(ExcelRenderContext context, Cell cell) {
        String command = context.getCommand();
        String key = findKey(command, 2);
        Map<String,ExcelTableDefinition> tables = context.getTables();
        if (Objects.isNull(key) || !tables.containsKey(key)) return;
        ExcelTableDefinition table = tables.get(key);
        int columnDepth = DocumentColumnUtil.maxDepthColumn(table.getColumns());
        shiftRowsDown(cell, columnDepth);
    }

    @Override
    public void render(ExcelRenderContext context, Cell cell) {
        String command = context.getCommand();
        String key = findKey(command, 2);
        Map<String,ExcelTableDefinition> tables = context.getTables();
        if (Objects.isNull(key) || !tables.containsKey(key)) return;
        ExcelTableDefinition table = tables.get(key);
        int columnDepth = DocumentColumnUtil.maxDepthColumn(table.getColumns());
        //shiftRowsDown(cell, columnDepth);
        renderColumn(table, cell.getSheet(), cell, context.getStyle(), columnDepth);
    }

    @Override
    public ExcelSectionRender getType() {
        return ExcelSectionRender.COLUMNS;
    }

    private void shiftRowsDown(Cell cell, int depth) {
        if (depth < 1) return;
        Sheet sheet = cell.getSheet();
        int indexRow = cell.getRowIndex();
        ExcelRowUtils.shiftRowsDown(sheet, indexRow + 1, depth);
    }

    private Deque<ColumnRenderContext> buildContext(ExcelTableDefinition table, Cell cell) {
        List<ColumnRenderContext> contexts = new ArrayList<>();
        int offset = cell.getColumnIndex();
        for (ExcelColumnDefinition column : table.getColumns()) {
            contexts.add(new ColumnRenderContext(column, offset, cell.getRowIndex(), 1));
            offset += width(column);
        }
        return new ArrayDeque<>(contexts);
    }


    private void renderColumn(ExcelTableDefinition table, Sheet sheet, Cell cell, CellStyle style, int maxDepth) {
        Deque<ColumnRenderContext> deque = buildContext(table, cell);
        while (!deque.isEmpty()) {
            ColumnRenderContext context = deque.poll();
            ExcelColumnDefinition column = context.column();
            int indexCell = context.indexCell();
            int indexRow = context.indexRow();
            int depth = context.depth();
            int rowSpan = maxDepth - depth + 1;
            isLeafColumn(column, sheet, style, rowSpan, indexRow, indexCell);
            Row rowRender = ExcelRowUtils.createRowByIndex(sheet, indexRow);
            Cell cellRender = ExcelCellUtils.createCellByRow(rowRender, indexCell);
            mapper.cloneStyle(cellRender, style);
            mapper.write(cellRender, column.getName(), column.getColumnStyle());
            int nextCellIndex = indexCell;
            for (ExcelColumnDefinition child : column.getChildren()) {
                deque.add(new ColumnRenderContext(child, nextCellIndex, indexRow + 1, depth + 1));
                nextCellIndex += width(child);
            }
        }
    }

    private void isLeafColumn(ExcelColumnDefinition column, Sheet sheet,CellStyle style ,int rowSpan, int indexRow, int indexCell) {
        boolean isLeaf = column.getChildren().isEmpty();
        if (!isLeaf) {
            ExcelCellUtils.merge(sheet, style, indexRow, indexRow, indexCell, indexCell + width(column) - 1);
        } else {
            if (rowSpan >= 1) {
                ExcelCellUtils.merge(sheet, style, indexRow, indexRow + rowSpan, indexCell, indexCell);
            }
        }
    }

    private int width(ExcelColumnDefinition node) {
        if (node.getChildren().isEmpty()) return 1;
        int sum = 0;
        for (ExcelColumnDefinition child : node.getChildren()) {
            sum += width(child);
        }
        return sum;
    }

}
