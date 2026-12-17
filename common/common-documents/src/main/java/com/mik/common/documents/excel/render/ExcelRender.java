package com.mik.common.documents.excel.render;

import com.mik.common.documents.excel.model.context.ExcelRenderContext;
import com.mik.common.documents.excel.model.enums.ExcelSectionRender;
import org.apache.poi.ss.usermodel.Cell;

public interface ExcelRender {

    void render(ExcelRenderContext context, Cell cell);

    default String[] toArgs(final String command) {
        return command.trim().replace("{{","").replace("}}", "").split("::");
    }

    default String findKey(final String command, final int index) {
        String[] args = toArgs(command);
        //if (args.length != 2) return null;
        return args[index];
    }

    ExcelSectionRender getType();

}
