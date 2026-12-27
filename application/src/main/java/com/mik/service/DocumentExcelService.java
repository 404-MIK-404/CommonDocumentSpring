package com.mik.service;


import com.mik.common.documents.excel.controller.CommonDocumentExcelController;
import com.mik.common.documents.shared.model.DocumentConfiguration;
import com.mik.common.documents.shared.model.TableTypedList;
import com.mik.model.TestResolutionExcelDto;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class DocumentExcelService {

    private final CommonDocumentExcelController controller;


    public ResponseEntity<byte[]> createExcelPrint() {
        List<TestResolutionExcelDto> values = new ArrayList<>();
        List<TableTypedList<?>> tableTypes = List.of(new TableTypedList<>(TestResolutionExcelDto.class, values));
        DocumentConfiguration configuration = DocumentConfiguration.builder()
                .tableTypes(tableTypes)
                .template("templates/excel/test_resolution.xlsx")
                .build();
        return controller.exportDocument(configuration);
    }

}
