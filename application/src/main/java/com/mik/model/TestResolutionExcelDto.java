package com.mik.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.mik.common.documents.excel.annotation.cell.ExcelCell;
import com.mik.common.documents.excel.annotation.column.ExcelColumn;
import com.mik.common.documents.excel.annotation.column.ExcelGroupColumn;
import com.mik.common.documents.excel.annotation.column.style.ExcelColumnStyle;
import com.mik.common.documents.excel.annotation.style.ExcelStyleCell;
import com.mik.common.documents.excel.annotation.table.ExcelTable;
import com.mik.common.documents.excel.annotation.table.ExcelTableGroupTotal;
import com.mik.common.documents.excel.annotation.table.ExcelTableTotal;
import com.mik.common.documents.excel.model.enums.ExcelTypeColumn;
import lombok.Builder;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.VerticalAlignment;

@Builder
@ExcelTable(
        id = "zaivbp_resolution",
        total = @ExcelTableTotal(
                totalspan = 1,
                name = "Итоги: "
        ),
        groups = {
                @ExcelTableGroupTotal(
                        field = "name",
                        name = "Итоги по названию: "
                ),
                @ExcelTableGroupTotal(
                        field = "kbk",
                        name = "Итоги по КБК: "
                ),
        }
)
@JsonIgnoreProperties(ignoreUnknown = true)
public record TestResolutionExcelDto(



        @ExcelColumnStyle(
                style = @ExcelStyleCell(
                        horizontal = HorizontalAlignment.CENTER,
                        vertical = VerticalAlignment.CENTER
                ),
                width = 68f
        )
        @ExcelColumn( name="Наименование",
                type = ExcelTypeColumn.FIELD ,
                cell = @ExcelCell(
                        type = String.class
                )
        )
        String name,

        @ExcelColumnStyle(
                style = @ExcelStyleCell(
                        horizontal = HorizontalAlignment.CENTER,
                        vertical = VerticalAlignment.CENTER
                ),
                width = 68f
        )
        @ExcelColumn(name = "КБК",
                type = ExcelTypeColumn.FIELD,
                cell = @ExcelCell(
                        type = String.class
                )
        )
        String kbk,

        @ExcelGroupColumn(name = "Первая группа")
        TestResolutionDetailExcelDto lbo,

        @ExcelGroupColumn(name = "Вторая группа")
        TestResolutionDetailExcelDto pofr

) {}
