package com.mik.common.documents.excel.model.render;

import com.mik.common.documents.excel.model.table.ExcelTableDefinition;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;

import java.util.List;
import java.util.Map;

public record RenderContext(
        Workbook workbook,
        Sheet sheet,
        List<Row> rows,
        Map<String, ExcelTableDefinition> tables,
        Map<String, Object> properties
) {
}
