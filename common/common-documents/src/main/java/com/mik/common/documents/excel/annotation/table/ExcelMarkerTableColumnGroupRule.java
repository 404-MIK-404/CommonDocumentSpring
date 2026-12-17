package com.mik.common.documents.excel.annotation.table;


import com.mik.common.documents.excel.model.enums.ExcelTypeTotal;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 *
 * Аннотация для описания правил итоговых значений при группировке данных в рамках таблицы Excel
 *
 * @see Target
 * @see Retention
 * @see ElementType#FIELD
 * @see RetentionPolicy#RUNTIME
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface ExcelMarkerTableColumnGroupRule {

    /** Поле класса **/
    String field();

    /** Итоговое значение **/
    ExcelTypeTotal total() default ExcelTypeTotal.NONE;

}
