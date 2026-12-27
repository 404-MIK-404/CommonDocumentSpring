package com.mik.common.documents.excel.model.total;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
public class ExcelTableTotalDefinition {


    private String name;

    private int totalspan;


}
