package com.mik.common.documents.excel.model.context;

import com.mik.common.documents.excel.model.table.ExcelTableDefinition;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Workbook;


import java.util.List;
import java.util.Map;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ExcelRenderContext {

    /** Оставляем **/
    private Map<String, Object> properties;

    /** Оставляем **/
    //private List<ExcelTableDefinition> table;

    private Map<String, ExcelTableDefinition> tables;

    private CellStyle style;

    private String command;

    /** Ключ для работы с property или таблицы **/
    //private String key;

    //private String command;

}
