package com.mik.common.documents.excel;


import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.mik.common.documents.excel.model.column.ExcelColumnDefinition;
import com.mik.common.documents.excel.model.enums.ExcelTypeTotal;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collectors;

public abstract class ExcelJsonDataExtraction<T> {

    protected static final ObjectMapper injector = new ObjectMapper();

    protected abstract T extract(JsonNode value);

    public T invoke(Object value, String path) {
        JsonNode node = injector.valueToTree(value);
        node = getJsonNodeByPath(node, path);
        return (T) extract(node);
    }

    public Object invokeDecimalByTypeTotal(ExcelColumnDefinition column, List<JsonNode> data, ExcelTypeTotal total) {
        if (Objects.isNull(data) || data.isEmpty()) return BigDecimal.ZERO;
        return data.stream().map(node ->
                toBigDecimal(invoke(node, column.getPath()))
        ).collect(total.getCollector());
    }

    public Object invokeDecimalByTypeTotal(ExcelColumnDefinition column, ArrayNode array, ExcelTypeTotal total) {
        if (Objects.isNull(array)) return BigDecimal.ZERO;
        return array.valueStream().map(node ->
                toBigDecimal(invoke(node, column.getPath()))
        ).collect(total.getCollector());
    }

    public JsonNode groupBy(List<JsonNode> nodes, List<String> fields) {
        return groupBy(nodes, fields, 0);
    }

    private JsonNode getJsonNodeByPath(JsonNode node,String path) {
        JsonNode current = node;
        for (String part : path.split("\\.")) {
            if (current == null) return null;
            current = current.get(part);
        }
        return current;
    }

    private JsonNode groupBy(List<JsonNode> nodes, List<String> fields, int level) {
        if (level == fields.size()) {
            ArrayNode leaf = injector.createArrayNode();
            leaf.addAll(nodes);
            return leaf;
        }
        String field = fields.get(level);
        Map<String, List<JsonNode>> grouped = nodes.stream()
                .collect(Collectors.groupingBy(
                        n -> n.path(field).asText(),
                        LinkedHashMap::new,
                        Collectors.toList()));

        ObjectNode obj = injector.createObjectNode();
        grouped.forEach((key, items) ->
                obj.set(key, groupBy(items, fields, level + 1))
        );
        return obj;
    }

    private BigDecimal toBigDecimal(Object value) {
        if (value == null) return BigDecimal.ZERO;
        if (value instanceof BigDecimal bd) return bd;
        if (value instanceof BigInteger bi) return new BigDecimal(bi);
        if (value instanceof Integer || value instanceof Long || value instanceof Short || value instanceof Byte) {
            return BigDecimal.valueOf(((Number) value).longValue());
        }
        if (value instanceof Number n) return new BigDecimal(n.toString());
        if (value instanceof String s && !s.isBlank()) return new BigDecimal(s.trim());
        return BigDecimal.ZERO;
    }



}
