package com.mik.common.documents.excel.annotation.column;

import com.mik.common.documents.excel.annotation.style.ExcelColorCell;
import com.mik.common.documents.excel.annotation.style.ExcelFormatCell;
import com.mik.common.documents.excel.annotation.style.ExcelStyleCell;
import com.mik.common.documents.excel.model.enums.ExcelTypeColumn;
import com.mik.common.documents.excel.model.enums.ExcelTypeTotal;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({})
@Retention(RetentionPolicy.RUNTIME)
public @interface ExcelTotal {

    /**
     * Тип колонки
     * Допустимые значения определены в {@link ExcelTypeColumn }
     *
     * @see ExcelTypeTotal
     * **/
    ExcelTypeTotal total() default ExcelTypeTotal.NONE;

    ExcelFormatCell format() default @ExcelFormatCell();

    ExcelStyleCell[] style() default {}; //@ExcelStyleCell();

    ExcelColorCell color() default @ExcelColorCell();

}
