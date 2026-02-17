# Drools Excel Decision Engine - Learning Edition

A comprehensive learning project demonstrating how to integrate **Drools 7.73** with **Excel sheets** for dynamic rule-based decision making. This project includes a web UI to visualize rule execution and loan application evaluation.

## 📚 Project Overview

This is an educational project that combines:
- **Drools 7.73** - Open source rule engine
- **Excel Integration** - Parse rules from Excel sheets
- **Spring Boot** - Web framework for REST API and UI
- **Apache POI** - Excel file reading and parsing
- **Gradle** - Build automation

## 🎯 Features

1. **Dynamic Rule Loading** - Upload Excel files and automatically generate Drools rules
2. **Rule Engine** - Execute rules on loan applications using Drools
3. **Web UI** - Interactive interface to test and visualize rule execution
4. **REST API** - API endpoints for programmatic access
5. **Real-time Evaluation** - Evaluate loan applications against dynamic rules

## 🏗️ Project Structure

```
drools-excel/
├── src/
│   ├── main/
│   │   ├── java/com/drools/excel/
│   │   │   ├── DroolsExcelApplication.java      # Main Spring Boot App
│   │   │   ├── model/
│   │   │   │   └── LoanApplication.java         # POJO for facts
│   │   │   ├── parser/
│   │   │   │   └── ExcelRuleParser.java         # Excel to DRL converter
│   │   │   ├── engine/
│   │   │   │   └── DroolsRuleEngine.java        # Drools execution engine
│   │   │   └── controller/
│   │   │       ├── LoanApplicationController.java # Web UI controller
│   │   │       └── LoanEvaluationApiController.java # REST API
│   │   └── resources/
│   │       ├── templates/
│   │       │   └── index.html                   # Web UI
│   │       ├── rules/
│   │       │   └── loan-rules.drl               # Sample DRL rules
│   │       └── application.yml                  # Configuration
├── build.gradle                                  # Gradle build configuration
└── README.md                                     # This file
```

## 🚀 Quick Start

### Prerequisites
- Java 11 or higher
- Gradle 6.0 or higher
- Excel file (for uploading rules) - optional

### Install and Run

1. **Clone/Navigate to project**
   ```bash
   cd d:\GitHub\Drools-Excel
   ```

2. **Build the project**
   ```bash
   gradle build
   ```

3. **Run the application**
   ```bash
   gradle bootRun
   ```

4. **Access the UI**
   Open your browser and navigate to:
   ```
   http://localhost:8080
   ```

## 📖 How to Use

### Option 1: Using the Web UI

1. **Open the Application**
   - Navigate to `http://localhost:8080`

2. **Upload Excel Rules (Optional)**
   - Click the upload area to select an Excel file
   - The system will parse the Excel file and generate Drools rules
   - View the generated DRL rules in the "Rules" tab

3. **Test Loan Application**
   - Fill in the loan application form with:
     - Applicant Name
     - Age
     - Annual Salary
     - Loan Amount
     - Credit Score
     - Employment Status
   - Click "Evaluate Loan"
   - View the decision result

4. **View Results**
   - See the approval/rejection status
   - Review the reason for the decision
   - All application details are displayed

### Option 2: Using the REST API

**Evaluate a Loan Application:**
```bash
curl -X POST http://localhost:8080/api/v1/evaluate-loan \
  -H "Content-Type: application/json" \
  -d '{
    "applicantName": "John Doe",
    "age": 35,
    "salary": 120000,
    "loanAmount": 350000,
    "creditScore": 750,
    "employmentStatus": "EMPLOYED"
  }'
```

**Health Check:**
```bash
curl http://localhost:8080/api/v1/health
```

## 📊 Excel Rule Format

To create your own Excel rules file:

| Rule Name | Condition 1 | Condition 2 | ... | Action |
|-----------|------------|------------|-----|--------|
| High Salary Check | salary >= 100000 | creditScore > 700 | | $loanApp.setLoanStatus("APPROVED"); $loanApp.setApprovalReason("High salary and good credit"); |
| Low Credit Check | creditScore <= 600 | | | $loanApp.setLoanStatus("REJECTED"); $loanApp.setApprovalReason("Credit score too low"); |

### Rules for Excel Content:
- **Row 1**: Column headers
- **Column 1**: Rule name
- **Columns 2-N**: Conditions to check
- **Last Column**: Action to execute

### Condition Syntax:
- Numeric comparisons: `salary >= 50000`, `age > 25`
- Text equality: `EMPLOYED` (for employment status)
- Wildcards: Use `*` to skip condition

## 🔧 Drools Rule Syntax

The project uses standard Drools Rule Language (DRL). Example:

```drools
rule "High Salary Approved"
    when
        $loanApp : LoanApplication( salary >= 100000, creditScore > 700 )
    then
        $loanApp.setLoanStatus("APPROVED");
        $loanApp.setApprovalReason("High salary and excellent credit score");
end
```

## 📝 Sample Loan Applications

Load sample applications to test:

1. **John Doe** - Age 35, Salary $120,000, Credit 750 ✓ Expected: APPROVED
2. **Jane Smith** - Age 28, Salary $75,000, Credit 680 ✓ Expected: APPROVED
3. **Bob Johnson** - Age 45, Salary $45,000, Credit 580 ✗ Expected: REJECTED
4. **Alice Brown** - Age 26, Salary $65,000, Credit 720 ✓ Expected: APPROVED
5. **Charlie Wilson** - Age 50, Salary $95,000, Credit 650 ✓ Expected: APPROVED

## 🎓 Learning Objectives

This project teaches:

1. **Drools Integration** - How to integrate rule engines in Java applications
2. **Excel Parsing** - Using Apache POI to read and parse Excel files
3. **Dynamic Rule Generation** - Converting structured data to DRL rules
4. **Spring Boot** - Building REST APIs and web applications
5. **Rule Engine Concepts** - Facts, rules, and inference engines

## 🔄 Workflow

```
User Input (Excel/Form)
    ↓
Parser / Validator
    ↓
DRL Rule Generation
    ↓
Drools Rule Engine
    ↓
Rule Matching & Firing
    ↓
Fact Modification
    ↓
Result Display
```

## 🐛 Troubleshooting

### Issue: Rules not loading
- **Solution**: Check Excel file format and structure
- Ensure headers match the format: Rule Name, Condition(s), Action

### Issue: Application won't start
- **Solution**: Check Java version (must be 11+)
- Run: `gradle clean build`

### Issue: Rules not firing
- **Solution**: Verify loan application values match rule conditions
- Check Debug logs: Set logging level to DEBUG in `application.yml`

## 📚 Additional Resources

- [Drools Documentation](https://www.drools.org/)
- [Apache POI Guide](https://poi.apache.org/)
- [Spring Boot Reference](https://spring.io/projects/spring-boot)
- [Gradle User Guide](https://docs.gradle.org/)

## 📄 License

Educational - Free to use for learning purposes

## ✨ Key Files Explanation

### `DroolsRuleEngine.java`
- Manages Drools KIE session
- Loads rules from DRL files
- Executes rules on facts

### `ExcelRuleParser.java`
- Parses Excel files
- Converts Excel data to DRL syntax
- Generates rule strings

### `LoanApplication.java`
- POJO representing loan application facts
- Contains properties: name, age, salary, creditScore, etc.

### `LoanApplicationController.java`
- Handles web UI requests
- File upload endpoint
- Loan evaluation endpoint

### `index.html`
- Interactive web interface
- Excel file upload
- Form for loan application
- Real-time results display

## 💡 Tips for Learning

1. Start by running sample applications
2. Review the generated DRL rules
3. Modify rule conditions and see results change
4. Create your own Excel file with custom rules
5. Explore the code to understand Drools integration

---

**Happy Learning!** 🚀

For questions or improvements, refer to the source code or Drools documentation.
