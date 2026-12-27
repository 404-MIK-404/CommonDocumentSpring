package com.mik.common.documents.excel.annotation.table;


import com.mik.common.documents.excel.model.enums.ExcelTypeTotal;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 *
 * Аннотация для описания правил группировки/итоговых данных в рамках таблицы Excel
 *
 * @see Target
 * @see Retention
 * @see ElementType#TYPE
 * @see RetentionPolicy#RUNTIME
 */
@Target({})
@Retention(RetentionPolicy.RUNTIME)
public @interface ExcelTableGroupTotal {

    /** Поле класса **/
    String field();

    /** Название итогового значения **/
    String name() default "Итого";

    /** Общая установка **/
    ExcelTypeTotal type() default ExcelTypeTotal.SUM;

    ExcelMarkerTableColumnGroupRule[] rules() default {};

}
