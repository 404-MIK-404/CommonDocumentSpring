package com.mik.common.documents.excel.service;


import com.mik.common.documents.excel.model.context.ExcelRenderContext;
import com.mik.common.documents.excel.model.enums.ExcelSectionRender;
import com.mik.common.documents.excel.model.render.RenderContext;
import com.mik.common.documents.excel.registry.ExcelRendererTemplateRegistry;
import com.mik.common.documents.excel.render.ExcelRender;
import com.mik.common.documents.excel.util.ExcelCellUtils;
import com.mik.common.documents.export.ExcelTemplateSyntax;
import com.mik.common.documents.util.DocumentReflectionUtils;
import lombok.AllArgsConstructor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
@AllArgsConstructor
public class DocumentExcelRenderService {

    private final Pattern pattern = Pattern.compile(ExcelTemplateSyntax.TOKEN_PATTERN);

    private final ExcelRendererTemplateRegistry registry;

    public void buildRender(RenderContext context) {
        List<Row> rows = context.rows();
        for (Row row : rows) {
            List<Cell> cells = DocumentReflectionUtils.stream(row.iterator()).toList();
            for (Cell cell : cells) {
                buildCellRender(context, cell);
                /*
                String value = ExcelCellUtils.getCellValue(cell);
                StringBuilder valueBuilder = new StringBuilder(value);
                Matcher matcher = pattern.matcher(value);
                while (matcher.find()) {
                    String command = matcher.group();
                    ExcelRender render = registry.findRenderByKey(command);
                    if (Objects.isNull(render)) continue;
                    ExcelRenderContext context1 = new ExcelRenderContext(context.properties(),context.tables(), command);
                    render.render(context1, cell);
                }
                ExcelCellUtils.setCellValue(cell, valueBuilder.toString());

                 */
            }
        }
    }

    public void buildCellRender(RenderContext context,Cell cell) {
        String value = ExcelCellUtils.getCellValue(cell);
        StringBuilder valueBuilder = new StringBuilder(value);
        Matcher matcher = pattern.matcher(value);
        while (matcher.find()) {
            String command = matcher.group();
            ExcelRender render = registry.findRenderByKey(command);
            if (Objects.isNull(render)) continue;
            ExcelRenderContext context1 = new ExcelRenderContext(context.properties(),context.tables(), command);
            render.render(context1, cell);
            //replaceAll(valueBuilder, command, "");
        }
        ExcelCellUtils.setCellValue(cell, valueBuilder.toString());
    }

    private void replaceAll(StringBuilder value, String from, String to) {
        if (Objects.isNull(value) || from.isEmpty()) return;
        int index = 0;
        while ((index = value.indexOf(from, index)) != -1) {
            value.replace(index, index + from.length(), to);
            index += to.length();
        }
    }

}
