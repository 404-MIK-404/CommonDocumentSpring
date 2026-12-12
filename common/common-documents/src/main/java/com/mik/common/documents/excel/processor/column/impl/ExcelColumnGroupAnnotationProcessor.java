package com.mik.common.documents.excel.processor.column.impl;

import com.mik.common.documents.excel.annotation.column.ExcelGroupColumn;
import com.mik.common.documents.excel.annotation.column.style.ExcelColumnStyle;
import com.mik.common.documents.excel.annotation.column.style.ExcelDataStyle;
import com.mik.common.documents.excel.factory.DocumentExcelDefinitionFactory;
import com.mik.common.documents.excel.model.column.ExcelColumnDefinition;
import com.mik.common.documents.excel.model.column.ExcelGroupColumnDefinition;
import com.mik.common.documents.excel.model.column.style.ExcelColumnStyleDefinition;
import com.mik.common.documents.excel.model.column.style.ExcelDataStyleDefinition;
import com.mik.common.documents.excel.model.context.ColumnContext;
import com.mik.common.documents.excel.processor.column.ExcelAnnotationProcessor;
import com.mik.common.documents.excel.util.DocumentExcelAnnotationUtil;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.util.List;
import java.util.Objects;

@Component
@AllArgsConstructor
public class ExcelColumnGroupAnnotationProcessor implements ExcelAnnotationProcessor<ColumnContext> {

    private final DocumentExcelDefinitionFactory factory;

    @Override
    public void process(List<ExcelColumnDefinition> columns, ColumnContext context) {
        ExcelGroupColumn annotation = (ExcelGroupColumn) context.annotation();
        Field field = context.field();
        Class<?> declaringClass = field.getType();
        ExcelColumnStyle columnStyle = field.getAnnotation(ExcelColumnStyle.class);
        ExcelDataStyle dataStyle = field.getAnnotation(ExcelDataStyle.class);
        ExcelColumnStyleDefinition styleColumnDefinition = factory.onCreateColumnStyle(columnStyle);
        ExcelDataStyleDefinition styleDataStyleDefinition = factory.onCreateDataStyle(dataStyle);
        ExcelColumnDefinition columnDefinition = factory.onCreateColumnDefinition(annotation, field.getName(), styleColumnDefinition, styleDataStyleDefinition);
        columnDefinition.setClazz(declaringClass);
        columns.add(columnDefinition);
    }

    @Override
    public Class<? extends Annotation> getAnnotationClass() {
        return ExcelGroupColumn.class;
    }
}
