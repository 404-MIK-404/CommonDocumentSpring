package com.mik.common.documents.excel.render.impl;

import com.mik.common.documents.excel.mapper.impl.ExcelCellStringMapper;
import com.mik.common.documents.excel.model.context.ExcelRenderContext;
import com.mik.common.documents.excel.model.enums.ExcelSectionRender;
import com.mik.common.documents.excel.render.ExcelRender;
import lombok.AllArgsConstructor;
import org.apache.poi.ss.usermodel.Cell;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.Objects;

@Component
@AllArgsConstructor
public class ExcelPropertiesRender implements ExcelRender {

    private final ExcelCellStringMapper mapper;

    @Override
    public void render(ExcelRenderContext context, Cell cell) {
        Map<String, Object> properties = context.getProperties();
        String command = context.getCommand();
        String key = findKey(command, 1);
        if (Objects.isNull(key)) {
            mapper.writeToCell(cell, "");
            return;
        }
        String property = String.valueOf(properties.get(key));
        String value = mapper.readFromCell(cell);
        property = value.replace(command,property);
        mapper.writeToCell(cell,property);
        /*
        Map<String, Object> properties = context.getProperties();
        String key = context.getKey();
        String cellValue = mapper.readFromCell(cell);
        String command = context.getCommand();
        String value = String.valueOf(properties.get(key));
        value = cellValue.replace(command,value);
        mapper.writeToCell(cell,value);

         */
    }

    @Override
    public ExcelSectionRender getType() {
        return ExcelSectionRender.PROPERTIES;
    }
}
