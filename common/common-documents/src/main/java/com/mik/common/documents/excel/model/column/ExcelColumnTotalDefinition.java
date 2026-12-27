package com.mik.common.documents.excel.model.column;

import com.mik.common.documents.excel.model.column.style.ExcelTotalStyleDefinition;
import com.mik.common.documents.excel.model.enums.ExcelTypeTotal;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ExcelColumnTotalDefinition {

    private ExcelTypeTotal total;

    private ExcelTotalStyleDefinition style;

}
