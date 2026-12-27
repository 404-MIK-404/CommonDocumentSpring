package com.mik.common.documents.excel.registry;

import com.mik.common.documents.excel.mapper.ExcelCellMapper;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
@AllArgsConstructor
public class ExcelCellMapperRegistry {

    private final Map<Class<?>, ExcelCellMapper<?>> mappers;

    @SuppressWarnings("unchecked")
    public <T> ExcelCellMapper<T> get(final Class<?> clazz) {
        return (ExcelCellMapper<T>) mappers.get(clazz);
    }

}
