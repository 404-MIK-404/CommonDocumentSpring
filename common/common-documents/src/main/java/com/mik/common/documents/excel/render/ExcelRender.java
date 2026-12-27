package com.mik.common.documents.excel.render;

import com.mik.common.documents.excel.model.context.ExcelRenderContext;
import com.mik.common.documents.excel.model.enums.ExcelSectionRender;
import org.apache.poi.ss.usermodel.Cell;

public interface ExcelRender {

    void buildRender(ExcelRenderContext context, Cell cell);

    void render(ExcelRenderContext context, Cell cell);

    default String[] toArgs(final String command) {
        return command.trim().replace("{{","").replace("}}", "").split(":{1,2}");
    }

    default String findKey(final String command, final int index) {
        String[] args = toArgs(command);
        return args[index];
    }

    ExcelSectionRender getType();

}
