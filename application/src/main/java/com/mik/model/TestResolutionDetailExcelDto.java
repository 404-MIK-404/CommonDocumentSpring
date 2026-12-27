package com.mik.model;

import com.mik.common.documents.excel.annotation.cell.ExcelCell;
import com.mik.common.documents.excel.annotation.column.ExcelColumn;
import com.mik.common.documents.excel.annotation.column.ExcelTotal;
import com.mik.common.documents.excel.annotation.column.style.ExcelColumnStyle;
import com.mik.common.documents.excel.annotation.column.style.ExcelDataStyle;
import com.mik.common.documents.excel.annotation.style.ExcelFormatCell;
import com.mik.common.documents.excel.annotation.style.ExcelStyleCell;
import com.mik.common.documents.excel.model.enums.ExcelTypeColumn;
import com.mik.common.documents.excel.model.enums.ExcelTypeTotal;
import lombok.Builder;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.VerticalAlignment;

import java.math.BigDecimal;

@Builder(toBuilder = true)
public record TestResolutionDetailExcelDto(


        @ExcelDataStyle(
                format = @ExcelFormatCell(
                        format = "0.00"
                ),
                style = @ExcelStyleCell(
                        horizontal = HorizontalAlignment.RIGHT,
                        vertical = VerticalAlignment.CENTER
                )
        )
        @ExcelColumnStyle(
                style = @ExcelStyleCell(
                        horizontal = HorizontalAlignment.CENTER,
                        vertical = VerticalAlignment.CENTER
                ),
                width = 20f
        )
        @ExcelColumn(
                name = "1 квартал",
                type = ExcelTypeColumn.FIELD,
                total = @ExcelTotal(
                        total = ExcelTypeTotal.SUM,
                        format = @ExcelFormatCell(
                                format = "0.00"
                        )
                ),
                cell = @ExcelCell(type = Number.class)
        )
        BigDecimal firstQuartile,


        @ExcelDataStyle(
                format = @ExcelFormatCell(
                        format = "0.00"
                ),
                style = @ExcelStyleCell(
                        horizontal = HorizontalAlignment.RIGHT,
                        vertical = VerticalAlignment.CENTER
                )
        )
        @ExcelColumnStyle(
                style = @ExcelStyleCell(
                        horizontal = HorizontalAlignment.CENTER,
                        vertical = VerticalAlignment.CENTER
                ),
                width = 20f
        )
        @ExcelColumn(
                name = "2 квартал",
                type = ExcelTypeColumn.FIELD,
                total = @ExcelTotal(
                        total = ExcelTypeTotal.SUM,
                        format = @ExcelFormatCell(
                                format = "0.00"
                        )
                ),
                cell = @ExcelCell(type = Number.class)
        )
        BigDecimal secondQuartile,



        @ExcelDataStyle(
                format = @ExcelFormatCell(
                        format = "0.00"
                ),
                style = @ExcelStyleCell(
                        horizontal = HorizontalAlignment.RIGHT,
                        vertical = VerticalAlignment.CENTER
                )
        )
        @ExcelColumnStyle(
                style = @ExcelStyleCell(
                        horizontal = HorizontalAlignment.CENTER,
                        vertical = VerticalAlignment.CENTER
                ),
                width = 32f
        )
        @ExcelColumn(
                name = "3 квартал",
                type = ExcelTypeColumn.FIELD,
                total = @ExcelTotal(
                        total = ExcelTypeTotal.SUM,
                        format = @ExcelFormatCell(
                                format = "0.00"
                        )
                ),
                cell = @ExcelCell(type = Number.class)
        )
        BigDecimal threeQuartile,


        @ExcelDataStyle(
                format = @ExcelFormatCell(
                        format = "0.00"
                ),
                style = @ExcelStyleCell(
                        horizontal = HorizontalAlignment.RIGHT,
                        vertical = VerticalAlignment.CENTER
                )
        )
        @ExcelColumnStyle(
                style = @ExcelStyleCell(
                        horizontal = HorizontalAlignment.CENTER,
                        vertical = VerticalAlignment.CENTER
                ),
                width = 32f
        )
        @ExcelColumn(
                name = "4 квартал",
                type = ExcelTypeColumn.FIELD,
                total = @ExcelTotal(
                        total = ExcelTypeTotal.SUM,
                        format = @ExcelFormatCell(
                                format = "0.00"
                        )
                ),
                cell = @ExcelCell(type = Number.class)
        ) BigDecimal fourQuartile,



        @ExcelDataStyle(
                format = @ExcelFormatCell(
                        format = "0.00"
                ),
                style = @ExcelStyleCell(
                        horizontal = HorizontalAlignment.RIGHT,
                        vertical = VerticalAlignment.CENTER
                )
        )
        @ExcelColumnStyle(
                style = @ExcelStyleCell(
                        horizontal = HorizontalAlignment.CENTER,
                        vertical = VerticalAlignment.CENTER,
                        bold = true
                ),
                width = 32f
        )
        @ExcelColumn(
                name = "ИТОГО",
                type = ExcelTypeColumn.FIELD,
                cell= @ExcelCell(type = Number.class),
                total = @ExcelTotal(
                        total = ExcelTypeTotal.SUM,
                        format = @ExcelFormatCell(
                                format = "0.00"
                        ),
                        style = @ExcelStyleCell(
                                horizontal = HorizontalAlignment.RIGHT,
                                vertical = VerticalAlignment.CENTER,
                                bold = true
                        )
                )
        ) BigDecimal all

) {
}
