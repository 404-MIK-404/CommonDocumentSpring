package com.mik.common.documents.excel.registry;

import com.mik.common.documents.excel.model.enums.ExcelSectionRender;
import com.mik.common.documents.excel.render.ExcelRender;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.Objects;

@Component
@AllArgsConstructor
public class ExcelRendererTemplateRegistry {

    private final Map<ExcelSectionRender, ExcelRender> renders;

    public ExcelRender get(ExcelSectionRender type) {
        return renders.get(type);
    }

    public ExcelRender findRenderByKey(String value) {
        value = value.replace("}}", "").replace("{{", "");
        ExcelSectionRender type = ExcelSectionRender.findRenderTokenByCommand(value);
        return Objects.isNull(type) ? null : renders.get(type);
    }





}
