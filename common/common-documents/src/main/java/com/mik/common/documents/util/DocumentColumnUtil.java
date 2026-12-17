package com.mik.common.documents.util;


import com.mik.common.documents.excel.model.column.ExcelColumnDefinition;
import lombok.experimental.UtilityClass;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

@UtilityClass
public class DocumentColumnUtil {

    
    public int maxDepthColumn(List<ExcelColumnDefinition> columns) {
        int depth = 0;
        Deque<ExcelColumnDefinition> nodes = new ArrayDeque<>();
        columns.stream().filter(ExcelColumnDefinition::isGroupingColumn).forEach(nodes::add);
        while (!nodes.isEmpty()) {
            ExcelColumnDefinition node = nodes.poll();
            if (!node.isGroupingColumn() || node.getChildren().isEmpty()) continue;
            int depthD = searchDepth(node, 0);
            depth = Math.max(depthD, depth);
        }
        return depth;
    }

    public static List<ExcelColumnDefinition> getColumnDefinitions(List<ExcelColumnDefinition> columns) {
        List<ExcelColumnDefinition> result = new ArrayList<>();
        columns.forEach(column -> {
            if (column.isGroupingColumn()) {
                result.addAll(getColumnDefinitions(column.getChildren()));
            } else {
                result.add(column);
            }
        });
        return result;
    }



    private int searchDepth(ExcelColumnDefinition node, int depth) {
        if (!node.isGroupingColumn() || node.getChildren().isEmpty()) return depth;
        int maxDepth = depth;
        for (ExcelColumnDefinition child : node.getChildren()) {
            int childDepth = searchDepth(child, depth + 1);
            maxDepth = Math.max(childDepth, maxDepth);
        }
        return maxDepth;
    }

}
