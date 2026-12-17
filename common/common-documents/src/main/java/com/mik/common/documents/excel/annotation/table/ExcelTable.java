package com.mik.common.documents.excel.annotation.table;


import com.mik.common.documents.excel.model.enums.ExcelMode;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 *
 * Аннотация для описания таблицы Excel
 *
 * @see Target
 * @see Retention
 * @see ElementType#TYPE
 * @see RetentionPolicy#RUNTIME
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface ExcelTable {

    ExcelMode mode() default ExcelMode.BOTH;

    /** ID таблицы **/
    String id() default "";

    ExcelTableTotal total() default @ExcelTableTotal;

    ExcelTableGroupTotal[] groups() default {};

    /** Количество колонок, занимаемых ячейкой. */
    //int totalspan() default 0;

    /** Аннотация, которая описывает как группировать данные для таблицы Excel  **/
    //ExcelGroupTableTotal[] groupTotals() default {};

    /**
     * Аннотация, которая описывает какие итоговые значения ставить для таблицы Excel
     * @TODO Переработать этот параметр !
     * **/
   // ExcelGroupTableTotal[] grandTotals() default {};



}
