package com.mik.controller;

import com.mik.service.DocumentExcelService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
@RequestMapping(value = "/documents/excel")
public class DocumentExcelController {

    private final DocumentExcelService service;

    @GetMapping("/")
    public String helloWorld() {
        return "Hello World";
    }

    @GetMapping("/file/print/")
    public ResponseEntity<byte[]> createFilePrint() {
        return service.createExcelPrint();
    }

}
