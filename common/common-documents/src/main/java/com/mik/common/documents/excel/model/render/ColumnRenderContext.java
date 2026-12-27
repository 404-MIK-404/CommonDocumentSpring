package com.mik.common.documents.excel.model.render;


import com.mik.common.documents.excel.model.column.ExcelColumnDefinition;

public record ColumnRenderContext(
        ExcelColumnDefinition column,
        int indexCell,
        int indexRow,
        int depth
) {
}
