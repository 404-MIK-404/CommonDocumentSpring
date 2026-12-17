package com.mik.common.documents.excel.annotation.table;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 *
 * Аннотация для описания правил итоговых данных в рамках таблицы Excel
 *
 * @see Target
 * @see Retention
 * @see ElementType#TYPE
 * @see RetentionPolicy#RUNTIME
 */
@Target({})
@Retention(RetentionPolicy.RUNTIME)
public @interface ExcelTableTotal {

    String name() default "Итого";

    int totalspan() default 0;


}
