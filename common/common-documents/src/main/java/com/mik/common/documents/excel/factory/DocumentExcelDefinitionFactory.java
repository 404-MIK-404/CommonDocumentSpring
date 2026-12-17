package com.mik.common.documents.excel.factory;


import com.fasterxml.jackson.databind.JsonNode;
import com.mik.common.documents.excel.annotation.column.ExcelColumn;
import com.mik.common.documents.excel.annotation.column.ExcelGroupColumn;
import com.mik.common.documents.excel.annotation.column.style.ExcelColumnStyle;
import com.mik.common.documents.excel.annotation.column.style.ExcelDataStyle;
import com.mik.common.documents.excel.annotation.style.ExcelColorCell;
import com.mik.common.documents.excel.annotation.style.ExcelStyleCell;
import com.mik.common.documents.excel.annotation.table.*;
import com.mik.common.documents.excel.model.column.ExcelColumnDefinition;
import com.mik.common.documents.excel.model.column.ExcelGroupColumnDefinition;
import com.mik.common.documents.excel.model.column.style.ExcelColumnStyleDefinition;
import com.mik.common.documents.excel.model.column.style.ExcelDataStyleDefinition;
import com.mik.common.documents.excel.model.enums.ExcelTypeTotal;
import com.mik.common.documents.excel.model.style.ExcelCellColorDefinition;
import com.mik.common.documents.excel.model.style.ExcelCellStyleDefinition;
import com.mik.common.documents.excel.model.table.ExcelTableDefinition;
import com.mik.common.documents.excel.model.total.*;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.stream.Collectors;

@Component
@AllArgsConstructor
public class DocumentExcelDefinitionFactory {


    public ExcelTableDefinition onCreateTableDefinition(ExcelTable annotation,Class<?> clazz, List<JsonNode> data) {
        ExcelTableTotalDefinition totalDefinition = onCreateExcelTableTotalDefinition(annotation.total());
        List<ExcelTableGroupTotalDefinition> totalGroupsDefinition = Arrays.stream(annotation.groups()).map(this::onCreateExcelTableGroupTotalDefinition).toList();
        return ExcelTableDefinition.builder()
                .totalGroups(totalGroupsDefinition)
                .mode(annotation.mode())
                .total(totalDefinition)
                .id(annotation.id())
                .clazz(clazz)
                .data(data)
                .build();
    }


    public ExcelColumnDefinition onCreateColumnDefinition(ExcelColumn annotation,String path, ExcelColumnStyleDefinition columnStyle, ExcelDataStyleDefinition dataStyle) {
        return ExcelColumnDefinition.builder()
                .columnStyle(columnStyle)
                .dataStyle(dataStyle)
                .total(annotation.total())
                .clazz(annotation.cell().type())
                .name(annotation.name())
                .span(annotation.span())
                .path(path)
                .build();
    }

    public ExcelColumnDefinition onCreateColumnDefinition(ExcelGroupColumn annotation, String path, ExcelColumnStyleDefinition columnStyle, ExcelDataStyleDefinition dataStyle) {
        return ExcelColumnDefinition.builder()
                .columnStyle(columnStyle)
                .dataStyle(dataStyle)
                .isGroupingColumn(true)
                .total(ExcelTypeTotal.NONE)
                .name(annotation.name())
                .path(path)
                .build();
    }


    public ExcelDataStyleDefinition onCreateDataStyle(ExcelDataStyle style) {
        if (Objects.isNull(style)) return null;
        return ExcelDataStyleDefinition.builder()
                .style(onCreateCellStyle(style.style()))
                .color(onCreateColorStyle(style.color()))
                .build();
    }


    public ExcelColumnStyleDefinition onCreateColumnStyle(ExcelColumnStyle style) {
        if (Objects.isNull(style)) return null;
        return ExcelColumnStyleDefinition.builder()
                .width(style.width())
                .style(onCreateCellStyle(style.style()))
                .color(onCreateColorStyle(style.color()))
                .build();
    }



    private ExcelCellStyleDefinition onCreateCellStyle(ExcelStyleCell style) {
        if (Objects.isNull(style)) return null;
        return ExcelCellStyleDefinition.builder()
                .horizontal(style.horizontal())
                .vertical(style.vertical())
                .bold(style.bold())
                .wrap(style.wrap())
                .isDecimal(style.isDecimal())
                .build();
    }


    private ExcelCellColorDefinition onCreateColorStyle(ExcelColorCell color) {
        if (Objects.isNull(color)) return null;
        return ExcelCellColorDefinition.builder()
                .color(color.color())
                .build();
    }

    private ExcelTableTotalDefinition onCreateExcelTableTotalDefinition(ExcelTableTotal annotation) {
        if (Objects.isNull(annotation)) return null;
        return ExcelTableTotalDefinition.builder()
                .name(annotation.name())
                .totalspan(annotation.totalspan())
                .build();
    }

    private ExcelTableGroupTotalDefinition onCreateExcelTableGroupTotalDefinition(ExcelTableGroupTotal annotation) {
        if (Objects.isNull(annotation)) return null;
        List<ExcelRuleTotalDefinition> rules = Arrays.stream(annotation.rules()).map(this::onCreateExcelRuleTotalDefinition)
                .filter(Objects::nonNull).toList();
        return ExcelTableGroupTotalDefinition.builder()
                .field(annotation.field())
                .name(annotation.name())
                .rules(rules)
                .build();
    }

    private ExcelRuleTotalDefinition onCreateExcelRuleTotalDefinition(ExcelMarkerTableColumnGroupRule annotation) {
        if (Objects.isNull(annotation)) return null;
        return ExcelRuleTotalDefinition.builder()
                .field(annotation.field())
                .type(annotation.total())
                .build();
    }

}
