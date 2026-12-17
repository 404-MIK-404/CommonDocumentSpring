package com.mik.common.documents.excel;


import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mik.common.documents.excel.model.column.ExcelColumnDefinition;
import com.mik.common.documents.excel.model.enums.ExcelTypeTotal;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;

public abstract class ExcelJsonDataExtraction<T> {

    protected static final ObjectMapper injector = new ObjectMapper();

    public abstract T extract(JsonNode value);

    public T invoke(Object value, String path) {
        JsonNode node = injector.valueToTree(value);
        node = getJsonNodeByPath(node, path);
        return (T) extract(node);
    }

    public Object invokeDecimalByTypeTotal(ExcelColumnDefinition column, List<JsonNode> data, ExcelTypeTotal total) {
        return data.stream().map(node ->
                (BigDecimal) invoke(node, column.getPath())
        ).collect(total.getCollector());
    }

    private JsonNode getJsonNodeByPath(JsonNode node,String path) {
        JsonNode current = node;
        for (String part : path.split("\\.")) {
            if (current == null) return null;
            current = current.get(part);
        }
        return current;
    }


}
