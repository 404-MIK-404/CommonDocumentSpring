package com.mik.common.documents.excel.model.render;


import com.mik.common.documents.excel.model.table.ExcelTableDefinition;
import org.apache.poi.ss.usermodel.Workbook;

import java.util.List;


public record WorkbookRenderContext(
        Workbook workbook,

        List<ExcelTableDefinition> tables
) {
}
