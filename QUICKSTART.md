# Quick Start Guide - Drools Excel Learning Project

## 🚀 Getting Started in 5 Minutes

### Step 1: Build the Project
```bash
cd d:\GitHub\Drools-Excel
gradle clean build
```

### Step 2: Run the Application
```bash
gradle bootRun
```

Wait for the message:
```
Drools Excel Application started successfully
```

### Step 3: Open in Browser
Navigate to: **http://localhost:8080**

### Step 4: Test the System

**Option A: Using Sample Data**
1. Click "Load Sample Data"
2. Click "Evaluate Loan"
3. See the result!

**Option B: Enter Custom Data**
1. Fill in all fields in the loan form
2. Click "Evaluate Loan"
3. View decision and reason

### Step 5: (Optional) Upload Excel Rules
1. Create an Excel file with rules (see format below)
2. Click upload area and select file
3. Click "Upload & Process"
4. New rules are now active in the engine

## 📊 Excel Rule File Format

Create an Excel file (.xlsx) with this structure:

| Column A | Column B | Column C | Column D | Column E |
|----------|----------|----------|----------|----------|
| Rule Name | Condition 1 | Condition 2 | Condition 3 | Action |
| High Income | salary >= 100000 | creditScore > 700 | * | $loanApp.setLoanStatus("APPROVED"); $loanApp.setApprovalReason("High income approved"); |
| Low Credit | creditScore <= 600 | * | * | $loanApp.setLoanStatus("REJECTED"); $loanApp.setApprovalReason("Poor credit"); |

### Symbols and Syntax:
- `*` = Skip this condition
- `>=`, `>`, `<`, `<=` = Numeric operators
- Field names: `salary`, `age`, `loanAmount`, `creditScore`, `employmentStatus`
- Actions: Drools action syntax

## 🎯 Example Test Cases

### Test 1: Should Be APPROVED ✓
- Name: Alice Johnson
- Age: 28
- Salary: $95,000
- Loan: $250,000
- Credit: 720
- Status: Employed

### Test 2: Should Be REJECTED ✗
- Name: Charlie Brown
- Age: 45
- Salary: $35,000
- Loan: $200,000
- Credit: 580
- Status: Unemployed

### Test 3: Should Be APPROVED ✓
- Name: Diana Prince
- Age: 32
- Salary: $125,000
- Loan: $350,000
- Credit: 750
- Status: Employed

## 🔧 Troubleshooting

### Port 8080 Already in Use
```bash
# Find process using port 8080
# Kill the process or use different port
gradle bootRun --args='--server.port=8081'
```

### Build Fails
```bash
# Clean rebuild
gradle clean build --refresh-dependencies
```

### Rules Not Firing
- Check Excel file format is .xlsx
- Verify column headers match exactly
- Ensure conditions use correct field names

## 📚 Key Concepts

### Fact
An object being evaluated (e.g., LoanApplication with properties)

### Rule
A condition + action pair that fires when conditions match

### Rule Engine
Evaluates facts against all rules and executes matching actions

### DRL (Drools Rule Language)
The syntax used to write Drools rules

## 🌐 API Endpoints

### Web UI
```
GET http://localhost:8080/
```

### Upload Excel Rules
```
POST http://localhost:8080/api/upload-excel
Form-param: file (multipart)
```

### Evaluate Loan (Web)
```
POST http://localhost:8080/api/evaluate
Body: { applicantName, age, salary, loanAmount, creditScore, employmentStatus }
```

### Evaluate Loan (REST API)
```
POST http://localhost:8080/api/v1/evaluate-loan
Body: { applicantName, age, salary, loanAmount, creditScore, employmentStatus }
```

### Health Check
```
GET http://localhost:8080/api/v1/health
```

### Get Sample Applications
```
GET http://localhost:8080/api/sample-applications
```

### Get Current Rules (DRL)
```
GET http://localhost:8080/api/rules
```

## 💡 Learning Tips

1. **Start Simple**: Test with sample data first
2. **Inspect Rules**: View the DRL to understand what's happening
3. **Modify Gradually**: Change one condition at a time and test
4. **Create Variations**: Upload different Excel files to see impact
5. **Check Logs**: Open browser console (F12) for debugging

## 🎓 What You're Learning

✓ Drools rule engine basics
✓ Excel file parsing (Apache POI)
✓ Spring Boot web application
✓ REST API development
✓ Dynamic rule generation
✓ Fact pattern matching
✓ Web UI integration

## 📞 Need Help?

1. Check README.md for detailed documentation
2. Review the logging output when running
3. Look at sample DRL rules in `src/main/resources/rules/loan-rules.drl`
4. Inspect the Excel rule format examples

---

**Ready to learn Drools? Let's go!** 🚀
