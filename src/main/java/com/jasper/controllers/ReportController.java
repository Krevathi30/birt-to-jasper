package com.jasper.controllers;

import com.jasper.service.ReportService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/reports")
public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @GetMapping(value = "/example", produces = MediaType.APPLICATION_PDF_VALUE)
    public ResponseEntity<byte[]> generateExampleReport() throws Exception {

        byte[] pdf = reportService.generateExampleReport();

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=example-report.pdf")
                .body(pdf);
    }
}
