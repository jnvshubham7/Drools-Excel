package com.drools.excel.controller;

import com.drools.excel.engine.DroolsRuleEngine;
import com.drools.excel.model.LoanApplication;
import com.drools.excel.parser.ExcelRuleParser;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

@Controller
@RequestMapping("/")
public class LoanApplicationController {
    private static final Logger logger = LoggerFactory.getLogger(LoanApplicationController.class);

    @Autowired
    private DroolsRuleEngine droolsRuleEngine;

    private String currentDrlRules = "";

    @GetMapping
    public String index(Model model) {
        model.addAttribute("hasRules", !currentDrlRules.isEmpty());
        return "index";
    }

    @PostMapping("/api/upload-excel")
    @ResponseBody
    public ResponseEntity<?> uploadExcel(@RequestParam("file") MultipartFile file) {
        try {
            // Save uploaded file
            Path tempDir = Files.createTempDirectory("drools-excel");
            Path filePath = tempDir.resolve(file.getOriginalFilename());
            file.transferTo(filePath.toFile());

            // Parse Excel to DRL
            ExcelRuleParser parser = new ExcelRuleParser();
            String drlContent = parser.parseExcelRules(filePath.toString());

            // Load rules into engine
            droolsRuleEngine.loadRulesFromDRL(drlContent);
            currentDrlRules = drlContent;

            logger.info("Excel file parsed and rules loaded successfully");

            return ResponseEntity.ok(new HashMap<String, Object>() {{
                put("success", true);
                put("message", "Excel file processed successfully");
                put("rulesGenerated", drlContent.split("rule").length - 1);
                put("rules", drlContent);
            }});

        } catch (IOException e) {
            logger.error("Error uploading Excel file", e);
            return ResponseEntity.badRequest().body(new HashMap<String, Object>() {{
                put("success", false);
                put("message", "Error processing Excel file: " + e.getMessage());
            }});
        }
    }

    @PostMapping("/api/evaluate")
    @ResponseBody
    public ResponseEntity<?> evaluateLoan(@RequestBody LoanApplication loanApplication) {
        try {
            LoanApplication result = droolsRuleEngine.evaluateLoanApplication(loanApplication);

            logger.info("Loan evaluated: {} - Status: {}", result.getApplicantName(), result.getLoanStatus());

            return ResponseEntity.ok(new HashMap<String, Object>() {{
                put("success", true);
                put("applicant", result.getApplicantName());
                put("loanStatus", result.getLoanStatus());
                put("approvalReason", result.getApprovalReason());
                put("details", result);
            }});

        } catch (Exception e) {
            logger.error("Error evaluating loan application", e);
            return ResponseEntity.badRequest().body(new HashMap<String, Object>() {{
                put("success", false);
                put("message", "Error evaluating loan: " + e.getMessage());
            }});
        }
    }

    @GetMapping("/api/sample-applications")
    @ResponseBody
    public ResponseEntity<?> getSampleApplications() {
        List<LoanApplication> samples = Arrays.asList(
                new LoanApplication("John Doe", 35, 120000, 350000, 750, "EMPLOYED"),
                new LoanApplication("Jane Smith", 28, 75000, 250000, 680, "EMPLOYED"),
                new LoanApplication("Bob Johnson", 45, 45000, 200000, 580, "SELF_EMPLOYED"),
                new LoanApplication("Alice Brown", 26, 65000, 200000, 720, "EMPLOYED"),
                new LoanApplication("Charlie Wilson", 50, 95000, 400000, 650, "EMPLOYED")
        );

        return ResponseEntity.ok(samples);
    }

    @GetMapping("/api/rules")
    @ResponseBody
    public ResponseEntity<?> getCurrentRules() {
        return ResponseEntity.ok(new HashMap<String, Object>() {{
            put("rules", currentDrlRules);
            put("hasRules", !currentDrlRules.isEmpty());
        }});
    }
}
