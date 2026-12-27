package com.mik.service;


import com.mik.common.documents.excel.controller.CommonDocumentExcelController;
import com.mik.common.documents.shared.model.DocumentConfiguration;
import com.mik.common.documents.shared.model.TableTypedList;
import com.mik.model.TestResolutionDetailExcelDto;
import com.mik.model.TestResolutionExcelDto;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class DocumentExcelService {

    private final CommonDocumentExcelController controller;

    public ResponseEntity<byte[]> createExcelPrint() {
        List<TestResolutionExcelDto> values = createTestData();
        List<TableTypedList<?>> tableTypes = List.of(new TableTypedList<>(TestResolutionExcelDto.class, values));
        DocumentConfiguration configuration = DocumentConfiguration.builder()
                .tableTypes(tableTypes)
                .template("templates/excel/test_resolution.xlsx")
                // .fileName("test_resolution.xlsx") // имя поля уточните в DocumentConfiguration
                .build();
        return controller.exportDocument(configuration);
    }

    private List<TestResolutionExcelDto> createTestData() {
        return List.of(
                row("Министерство образования", "07401010000000000244",
                        detail("1000000.00", "1200000.50", "900000.00", "1100000.00"),
                        detail("500000.00", "450000.00", "600000.00", "550000.25")),
                row("Министерство образования", "07401010000000000244",
                        detail("250000.10", "300000.00", "275000.00", "310000.40"),
                        detail("100000.00", "120000.00", "90000.00", "110000.00")),
                row("Министерство образования", "07401020000000000612",
                        detail("800000.00", "820000.00", "790000.00", "860000.00"),
                        detail("300000.00", "310000.00", "305000.00", "315000.00")),
                row("Министерство здравоохранения", "05601030000000000321",
                        detail("2000000.00", "2100000.00", "1950000.75", "2200000.00"),
                        detail("700000.00", "720000.00", "710000.00", "730000.00")),
                row("Министерство здравоохранения", "05601030000000000321",
                        detail("0.00", "50000.00", "0.00", "75000.00"),
                        detail("10000.00", "0.00", "15000.00", "0.00")),
                row("Министерство культуры", "05701040000000000540",
                        detail("123456.78", "234567.89", "345678.90", "456789.01"),
                        TestResolutionDetailExcelDto.builder().build())
        );
    }

    private TestResolutionExcelDto row(String name, String kbk,
                                       TestResolutionDetailExcelDto lbo,
                                       TestResolutionDetailExcelDto pofr) {
        return TestResolutionExcelDto.builder()
                .name(name)
                .kbk(kbk)
                .lbo(lbo)
                .pofr(pofr)
                .build();
    }

    private TestResolutionDetailExcelDto detail(String q1, String q2, String q3, String q4) {
        BigDecimal a = new BigDecimal(q1);
        BigDecimal b = new BigDecimal(q2);
        BigDecimal c = new BigDecimal(q3);
        BigDecimal d = new BigDecimal(q4);
        return TestResolutionDetailExcelDto.builder()
                .firstQuartile(a)
                .secondQuartile(b)
                .threeQuartile(c)
                .fourQuartile(d)
                .all(a.add(b).add(c).add(d))
                .build();
    }
}