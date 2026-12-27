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

    int data_width() default -1;

    ExcelTableTotal total() default @ExcelTableTotal;

    ExcelTableGroupTotal[] groups() default {};

}
