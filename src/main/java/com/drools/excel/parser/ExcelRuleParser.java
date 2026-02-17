package com.drools.excel.parser;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.*;

public class ExcelRuleParser {
    private static final Logger logger = LoggerFactory.getLogger(ExcelRuleParser.class);

    /**
     * Parse Excel file and convert to DRL rules
     * Excel format:
     * Row 1: Headers - Rule Name | Condition 1 | Condition 2 | ... | Action
     * Row 2+: Data - rule name | condition values | ... | action
     */
    public String parseExcelRules(String excelFilePath) throws IOException {
        StringBuilder drlRules = new StringBuilder();
        drlRules.append("package com.drools.excel.rules;\n");
        drlRules.append("import com.drools.excel.model.LoanApplication;\n\n");

        try (FileInputStream fileInputStream = new FileInputStream(excelFilePath)) {
            Workbook workbook = new XSSFWorkbook(fileInputStream);
            Sheet sheet = workbook.getSheetAt(0);

            // Get headers from first row
            Row headerRow = sheet.getRow(0);
            List<String> headers = new ArrayList<>();
            for (Cell cell : headerRow) {
                headers.add(cell.getStringCellValue().trim());
            }

            logger.info("Headers: {}", headers);

            int ruleCount = 0;
            // Parse data rows (starting from row 1)
            for (int rowNum = 1; rowNum <= sheet.getLastRowNum(); rowNum++) {
                Row row = sheet.getRow(rowNum);
                if (row == null) continue;

                String ruleName = getCellValue(row.getCell(0));
                if (ruleName == null || ruleName.isEmpty()) continue;

                ruleCount++;
                drlRules.append(generateRule(ruleName, headers, row, ruleCount));
            }

            workbook.close();
            logger.info("Generated {} rules from Excel file", ruleCount);

        } catch (IOException e) {
            logger.error("Error parsing Excel file: {}", excelFilePath, e);
            throw e;
        }

        return drlRules.toString();
    }

    private String generateRule(String ruleName, List<String> headers, Row dataRow, int ruleIndex) {
        StringBuilder rule = new StringBuilder();
        rule.append("rule \"").append(ruleName).append("\"\n");
        rule.append("    when\n");
        rule.append("        $loanApp : LoanApplication(\n");

        // Build conditions from Excel data
        List<String> conditions = new ArrayList<>();
        for (int i = 1; i < headers.size() - 1; i++) {
            String header = headers.get(i);
            String condition = buildCondition(header, getCellValue(dataRow.getCell(i)));
            if (condition != null && !condition.isEmpty()) {
                conditions.add(condition);
            }
        }

        rule.append(String.join(",\n            ", conditions));
        rule.append("\n        )\n");

        // Build action
        String action = getCellValue(dataRow.getCell(headers.size() - 1));
        rule.append("    then\n");
        rule.append("        ").append(action).append(";\n");
        rule.append("end\n\n");

        return rule.toString();
    }

    private String buildCondition(String fieldName, String value) {
        if (value == null || value.isEmpty() || value.equals("*")) {
            return null;
        }

        // Parse condition from Excel value
        // Examples: "age > 25", "salary >= 50000", "creditScore > 700"
        
        fieldName = fieldName.trim().toLowerCase();
        value = value.trim();

        if (value.contains(">") || value.contains("<") || value.contains("=")) {
            return fieldName + " " + value;
        }

        // Handle equality
        if (fieldName.equals("employmentStatus")) {
            return fieldName + " == \"" + value + "\"";
        }

        // Default numeric comparison if value is numeric
        try {
            Double.parseDouble(value);
            return fieldName + " >= " + value;
        } catch (NumberFormatException e) {
            return fieldName + " == \"" + value + "\"";
        }
    }

    private String getCellValue(Cell cell) {
        if (cell == null) {
            return "";
        }

        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue();
            case NUMERIC:
                return String.valueOf((int) cell.getNumericCellValue());
            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());
            default:
                return "";
        }
    }
}
