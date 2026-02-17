package com.drools.excel.engine;

import com.drools.excel.model.LoanApplication;
import org.drools.template.ObjectDataCompiler;
import org.kie.api.KieServices;
import org.kie.api.builder.KieBuilder;
import org.kie.api.builder.KieFileSystem;
import org.kie.api.builder.Message;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.Collection;

public class DroolsRuleEngine {
    private static final Logger logger = LoggerFactory.getLogger(DroolsRuleEngine.class);
    private KieSession kieSession;
    private KieContainer kieContainer;

    public DroolsRuleEngine() {
        initializeKieContainer();
    }

    private void initializeKieContainer() {
        try {
            KieServices kieServices = KieServices.Factory.get();
            KieFileSystem kieFileSystem = kieServices.newKieFileSystem();

            // Add default rules
            String drlContent = getDefaultRules();
            kieFileSystem.write("src/main/resources/rules/loan-rules.drl", 
                    kieServices.getResources().newClassPathResource("rules/loan-rules.drl"));

            // Create KieBuilder and build
            KieBuilder kieBuilder = kieServices.newKieBuilder(kieFileSystem);
            kieBuilder.buildAll();

            if (kieBuilder.getResults().hasMessages(Message.Level.ERROR)) {
                logger.error("Build Failed with errors: {}", kieBuilder.getResults().getMessages());
            }

            kieContainer = kieServices.newKieContainer(kieServices.getRepository()
                    .getDefaultReleaseId());

        } catch (Exception e) {
            logger.warn("Could not load from classpath, using programmatic approach");
            initializeWithProgrammaticRules();
        }
    }

    private void initializeWithProgrammaticRules() {
        KieServices kieServices = KieServices.Factory.get();
        KieFileSystem kieFileSystem = kieServices.newKieFileSystem();

        String drlContent = getDefaultRules();
        kieFileSystem.write("src/main/resources/rules/loan-rules.drl", 
                kieServices.getResources().newByteArrayResource(drlContent.getBytes()));

        KieBuilder kieBuilder = kieServices.newKieBuilder(kieFileSystem);
        kieBuilder.buildAll();

        kieContainer = kieServices.newKieContainer(kieServices.getRepository()
                .getDefaultReleaseId());
    }

    private String getDefaultRules() {
        return "package com.drools.excel.rules\n" +
                "import com.drools.excel.model.LoanApplication\n\n" +
                "rule \"High Salary Approved\"\n" +
                "    when\n" +
                "        $loanApp : LoanApplication( salary >= 100000, creditScore > 700 )\n" +
                "    then\n" +
                "        $loanApp.setLoanStatus(\"APPROVED\");\n" +
                "        $loanApp.setApprovalReason(\"High salary and good credit score\");\n" +
                "        System.out.println(\"Rule Fired: High Salary Approved\");\n" +
                "end\n\n" +
                "rule \"Medium Salary with Good Credit\"\n" +
                "    when\n" +
                "        $loanApp : LoanApplication( salary >= 50000, salary < 100000, creditScore > 650 )\n" +
                "    then\n" +
                "        $loanApp.setLoanStatus(\"APPROVED\");\n" +
                "        $loanApp.setApprovalReason(\"Medium salary with acceptable credit score\");\n" +
                "        System.out.println(\"Rule Fired: Medium Salary with Good Credit\");\n" +
                "end\n\n" +
                "rule \"Low Credit Score Rejected\"\n" +
                "    when\n" +
                "        $loanApp : LoanApplication( creditScore <= 600 )\n" +
                "    then\n" +
                "        $loanApp.setLoanStatus(\"REJECTED\");\n" +
                "        $loanApp.setApprovalReason(\"Credit score too low\");\n" +
                "        System.out.println(\"Rule Fired: Low Credit Score Rejected\");\n" +
                "end\n\n" +
                "rule \"Young Applicant with Good Salary\"\n" +
                "    when\n" +
                "        $loanApp : LoanApplication( age >= 22, age <= 30, salary >= 60000, creditScore > 650 )\n" +
                "    then\n" +
                "        $loanApp.setLoanStatus(\"APPROVED\");\n" +
                "        $loanApp.setApprovalReason(\"Young professional with good income\");\n" +
                "        System.out.println(\"Rule Fired: Young Applicant with Good Salary\");\n" +
                "end\n";
    }

    public void loadRulesFromDRL(String drlContent) {
        KieServices kieServices = KieServices.Factory.get();
        KieFileSystem kieFileSystem = kieServices.newKieFileSystem();

        kieFileSystem.write("src/main/resources/rules/dynamic-rules.drl",
                kieServices.getResources().newByteArrayResource(drlContent.getBytes()));

        KieBuilder kieBuilder = kieServices.newKieBuilder(kieFileSystem);
        kieBuilder.buildAll();

        if (kieBuilder.getResults().hasMessages(Message.Level.ERROR)) {
            logger.error("Build Failed: {}", kieBuilder.getResults().getMessages());
            throw new RuntimeException("Failed to build rules");
        }

        kieContainer = kieServices.newKieContainer(kieServices.getRepository()
                .getDefaultReleaseId());
    }

    public LoanApplication evaluateLoanApplication(LoanApplication loanApplication) {
        if (kieSession != null) {
            kieSession.dispose();
        }

        kieSession = kieContainer.newKieSession();
        kieSession.insert(loanApplication);
        kieSession.fireAllRules();
        kieSession.dispose();

        logger.info("Loan Application evaluated: {}", loanApplication);
        return loanApplication;
    }

    public Collection<LoanApplication> evaluateMultipleApplications(Collection<LoanApplication> applications) {
        Collection<LoanApplication> results = new ArrayList<>();

        for (LoanApplication app : applications) {
            results.add(evaluateLoanApplication(app));
        }

        return results;
    }

    public void dispose() {
        if (kieSession != null) {
            kieSession.dispose();
        }
    }
}
