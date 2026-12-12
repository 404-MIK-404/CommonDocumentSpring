package com.mik.common.documents.excel.model.column;


import com.mik.common.documents.excel.model.column.style.ExcelColumnStyleDefinition;
import com.mik.common.documents.excel.model.column.style.ExcelDataStyleDefinition;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ExcelGroupColumnDefinition {

    private String title;

    private String path;

    private ExcelColumnStyleDefinition columnStyle;

    private ExcelDataStyleDefinition dataStyle;

    private List<ExcelColumnDefinition> columns;

}
