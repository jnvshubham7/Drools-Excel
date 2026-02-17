package com.drools.excel.controller;

import com.drools.excel.engine.DroolsRuleEngine;
import com.drools.excel.model.LoanApplication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/v1")
@CrossOrigin(origins = "*")
public class LoanEvaluationApiController {

    @Autowired
    private DroolsRuleEngine droolsRuleEngine;

    @PostMapping("/evaluate-loan")
    public ResponseEntity<?> evaluateLoan(@RequestBody LoanApplication loanApplication) {
        LoanApplication result = droolsRuleEngine.evaluateLoanApplication(loanApplication);
        
        return ResponseEntity.ok(new HashMap<String, Object>() {{
            put("success", true);
            put("data", result);
        }});
    }

    @GetMapping("/health")
    public ResponseEntity<?> health() {
        return ResponseEntity.ok(new HashMap<String, Object>() {{
            put("status", "UP");
            put("message", "Drools Excel Learning Application is running");
            put("version", "1.0.0");
        }});
    }
}
