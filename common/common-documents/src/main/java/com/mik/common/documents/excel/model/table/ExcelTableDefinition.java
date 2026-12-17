package com.mik.common.documents.excel.model.table;

import com.fasterxml.jackson.databind.JsonNode;
import com.mik.common.documents.excel.model.enums.ExcelMode;
import com.mik.common.documents.excel.model.column.ExcelColumnDefinition;
import com.mik.common.documents.excel.model.total.ExcelGrandTotalDefinition;
import com.mik.common.documents.excel.model.total.ExcelGroupTotalDefinition;
import com.mik.common.documents.excel.model.total.ExcelTableGroupTotalDefinition;
import com.mik.common.documents.excel.model.total.ExcelTableTotalDefinition;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;


import java.util.ArrayList;
import java.util.List;

@Data
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
public class ExcelTableDefinition {

    private String id;

    private ExcelMode mode;

    private Class<?> clazz;

    @Builder.Default
    private List<JsonNode> data = new ArrayList<>();

    @Builder.Default
    private List<ExcelColumnDefinition> columns = new ArrayList<>();

    private ExcelTableTotalDefinition total;

    @Builder.Default
    private List<ExcelTableGroupTotalDefinition> totalGroups = new ArrayList<>();

    //@Builder.Default
    //private List<ExcelGrandTotalDefinition> grandTotals = new ArrayList<>();

    //@Builder.Default
    //private List<ExcelGroupTotalDefinition> groupTotals = new ArrayList<>();

    private int totalspan;

    /*
    @Builder.Default
    private ExcelMarkerTable table = null;

    private Class<?> clazz;

    @Builder.Default
    private List<JsonNode> data = new ArrayList<>();

    @Builder.Default
    private List<ExcelColumnDefinition> columns = new ArrayList<>();

    @Builder.Default
    private List<ExcelGrandTotalDefinition> grandTotals = new ArrayList<>();

    @Builder.Default
    private List<ExcelGroupTotalDefinition> groupTotals = new ArrayList<>();

    @Builder.Default
    private int totalColspan = 0;

     */

}
