package com.mik.common.documents.excel.mapper;

import com.mik.common.documents.excel.ExcelJsonDataExtraction;
import com.mik.common.documents.excel.model.column.ExcelColumnDefinition;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;

public abstract class ExcelCellMapper<T> extends ExcelJsonDataExtraction<T> {

    public abstract void writeToCell(Cell cell, T value, ExcelColumnDefinition column);

    public abstract void writeToCell(Cell cell, T value, ExcelColumnDefinition column, CellStyle baseStyle);

    public abstract void  writeToCell(Cell cell, T value);

    public abstract T readFromCell(Cell cell);

    public abstract Class<T> getTypeMapper();


}
