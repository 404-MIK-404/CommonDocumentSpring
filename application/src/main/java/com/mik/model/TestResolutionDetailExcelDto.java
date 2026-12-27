package com.mik.model;

import com.mik.common.documents.excel.annotation.cell.ExcelCell;
import com.mik.common.documents.excel.annotation.column.ExcelColumn;
import com.mik.common.documents.excel.annotation.column.style.ExcelColumnStyle;
import com.mik.common.documents.excel.annotation.style.ExcelStyleCell;
import com.mik.common.documents.excel.model.enums.ExcelTypeColumn;
import com.mik.common.documents.excel.model.enums.ExcelTypeTotal;
import lombok.Builder;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.VerticalAlignment;

import java.math.BigDecimal;

@Builder(toBuilder = true)
public record TestResolutionDetailExcelDto(


        @ExcelColumnStyle(
                style = @ExcelStyleCell(
                        horizontal = HorizontalAlignment.CENTER,
                        vertical = VerticalAlignment.CENTER,
                        isDecimal = true
                ),
                width = 20f
        )
        @ExcelColumn(
                name = "1 квартал",
                type = ExcelTypeColumn.FIELD,
                total = ExcelTypeTotal.SUM,
                cell = @ExcelCell(type = Number.class)
        )
        BigDecimal firstQuartile,

        @ExcelColumnStyle(
                style = @ExcelStyleCell(
                        horizontal = HorizontalAlignment.CENTER,
                        vertical = VerticalAlignment.CENTER,
                        isDecimal = true
                ),
                width = 20f
        )
        @ExcelColumn(
                name = "2 квартал",
                type = ExcelTypeColumn.FIELD,
                total = ExcelTypeTotal.SUM,
                cell = @ExcelCell(type = Number.class)
        )
        BigDecimal secondQuartile,


        @ExcelColumnStyle(
                style = @ExcelStyleCell(
                        horizontal = HorizontalAlignment.CENTER,
                        vertical = VerticalAlignment.CENTER,
                        isDecimal = true
                ),
                width = 32f
        )
        @ExcelColumn(
                name = "3 квартал",
                type = ExcelTypeColumn.FIELD,
                total = ExcelTypeTotal.SUM,
                cell = @ExcelCell(type = Number.class)
        )
        BigDecimal threeQuartile,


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
                total = ExcelTypeTotal.SUM,
                cell = @ExcelCell(type = Number.class)
        ) BigDecimal fourQuartile,


        @ExcelColumnStyle(
                style = @ExcelStyleCell(
                        horizontal = HorizontalAlignment.CENTER,
                        vertical = VerticalAlignment.CENTER,
                        bold = true,
                        isDecimal = true
                ),
                width = 32f
        )
        @ExcelColumn(
                name = "ИТОГО",
                type = ExcelTypeColumn.FIELD,
                cell= @ExcelCell(type = Number.class),
                total = ExcelTypeTotal.SUM
        ) BigDecimal all

) {
}
