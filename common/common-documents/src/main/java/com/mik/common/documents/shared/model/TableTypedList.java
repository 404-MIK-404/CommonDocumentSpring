package com.mik.common.documents.shared.model;

import java.util.List;

public record TableTypedList<T>(
        Class<T> type,
        List<T> data
) {
}
