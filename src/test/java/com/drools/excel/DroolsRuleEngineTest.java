package com.drools.excel;

import com.drools.excel.engine.DroolsRuleEngine;
import com.drools.excel.model.LoanApplication;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class DroolsRuleEngineTest {

    private DroolsRuleEngine ruleEngine;

    @Before
    public void setUp() {
        ruleEngine = new DroolsRuleEngine();
    }

    @Test
    public void testHighSalaryApproved() {
        LoanApplication app = new LoanApplication("John Doe", 35, 120000, 350000, 750, "EMPLOYED");
        LoanApplication result = ruleEngine.evaluateLoanApplication(app);

        assertEquals("APPROVED", result.getLoanStatus());
        assertNotNull(result.getApprovalReason());
        System.out.println("Test 1 Passed: " + result);
    }

    @Test
    public void testMediumSalaryApproved() {
        LoanApplication app = new LoanApplication("Jane Smith", 28, 75000, 250000, 680, "EMPLOYED");
        LoanApplication result = ruleEngine.evaluateLoanApplication(app);

        assertEquals("APPROVED", result.getLoanStatus());
        System.out.println("Test 2 Passed: " + result);
    }

    @Test
    public void testLowCreditRejected() {
        LoanApplication app = new LoanApplication("Bob Johnson", 45, 45000, 200000, 580, "UNEMPLOYED");
        LoanApplication result = ruleEngine.evaluateLoanApplication(app);

        assertEquals("REJECTED", result.getLoanStatus());
        assertEquals("Credit score is too low for approval", result.getApprovalReason());
        System.out.println("Test 3 Passed: " + result);
    }

    @Test
    public void testYoungProfessionalApproved() {
        LoanApplication app = new LoanApplication("Alice Brown", 26, 65000, 200000, 720, "EMPLOYED");
        LoanApplication result = ruleEngine.evaluateLoanApplication(app);

        assertEquals("APPROVED", result.getLoanStatus());
        System.out.println("Test 4 Passed: " + result);
    }

    @Test
    public void testMultipleApplications() {
        LoanApplication app1 = new LoanApplication("Test User 1", 30, 90000, 300000, 700, "EMPLOYED");
        LoanApplication app2 = new LoanApplication("Test User 2", 40, 80000, 250000, 600, "SELF_EMPLOYED");

        LoanApplication result1 = ruleEngine.evaluateLoanApplication(app1);
        LoanApplication result2 = ruleEngine.evaluateLoanApplication(app2);

        assertNotNull(result1.getLoanStatus());
        assertNotNull(result2.getLoanStatus());
        System.out.println("Test 5 Passed: Multiple applications evaluated");
    }
}
