package com.mik.common.documents.excel.model.total;


import com.mik.common.documents.excel.model.enums.ExcelTypeTotal;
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
public class ExcelTableGroupTotalDefinition {

    private String field;

    private String name;

    private ExcelTypeTotal total;

    @Builder.Default
    private List<ExcelRuleTotalDefinition> rules = new ArrayList<>();


}
