# FAQ & Troubleshooting Guide

## 🤔 Frequently Asked Questions

### Q1: What is Drools?
**A**: Drools is an open-source rule engine written in Java. It allows you to separate business logic (rules) from application code, making rules easier to manage and update.

### Q2: What is a "Fact" in Drools?
**A**: A fact is any Java object that the rule engine evaluates. In our project, `LoanApplication` is a fact with properties like salary, age, credit score, etc.

### Q3: What is the "then" and "when" in DRL rules?
**A**: 
- **when**: Conditions that must match for the rule to fire
- **then**: Actions executed when conditions match

```drools
rule "Example"
    when
        // CONDITIONS (facts matching)
        LoanApplication( salary > 50000 )
    then
        // ACTIONS (what to do)
        System.out.println("High salary!");
end
```

### Q4: How many rules can I create?
**A**: There's no hard limit, but practical performance depends on:
- Rule complexity
- Number of conditions
- Fact properties
- System resources

For learning: 10-50 rules is typical. For production: 100-500+ rules is common.

### Q5: Can I mix Excel and DRL rules?
**A**: Yes. You can:
- Upload Excel rules (they get converted to DRL)
- Then manually add more DRL rules
- The engine executes all of them

### Q6: What happens if multiple rules match?
**A**: All matching rules execute sequentially. This allows complex decision logic where multiple rules can fire.

### Q7: How do I update rules without restarting?
**A**: Upload a new Excel file with updated rules. The engine immediately loads the new rules.

### Q8: Can I export rules to Excel?
**A**: Not currently in this learning version. You'd need to manually convert DRL back to Excel format.

---

## 🐛 Troubleshooting

### Issue 1: Application won't start
```
Error: Could not create the Java Virtual Machine
```

**Solutions**:
1. Check Java version: `java -version` (Must be Java 11+)
2. Check available disk space (Gradle needs ~500MB)
3. Check available memory (at least 2GB RAM)

---

### Issue 2: Port 8080 already in use
```
Address already in use: bind
```

**Solutions**:

**Windows**:
```bash
# Find process using port 8080
netstat -ano | findstr :8080

# Kill process (replace PID with actual process ID)
taskkill /PID <PID> /F

# Or use different port in application.yml:
server:
  port: 8081
```

**Mac/Linux**:
```bash
# Find process
lsof -i :8080

# Kill process
kill -9 <PID>

# Or use different port
```

---

### Issue 3: Build fails with dependency errors
```
Could not resolve all artifacts for configuration ':compileClasspath'
```

**Solutions**:
```bash
# Clean build
gradle clean build --refresh-dependencies

# Clear Gradle cache
rm -rf ~/.gradle/caches

# Rebuild
gradle build
```

---

### Issue 4: Rules not firing
```
Expected APPROVED but got PENDING
```

**Causes & Solutions**:

1. **Conditions too strict**
   - Verify loan data matches conditions
   - Example: rule requires salary >= 100000, but data has 95000

2. **Typo in field names**
   - Check field names match exactly: `salary`, not `Salary` or `SALARY`
   - Check property names in LoanApplication class

3. **Logic error in rules**
   - Review conditions step by step
   - Ensure operators are correct (>, <, >=, <=)

4. **Excel parsing error**
   - Verify Excel file format matches template
   - Check column headers exactly

---

### Issue 5: Excel file upload fails
```
Error processing Excel file
```

**Solutions**:

1. **Wrong file format**
   - Must be .xlsx (Excel 2007+)
   - Not .xls (older Excel) or .csv

2. **Corrupted file**
   - Try re-saving the file in Excel
   - Ensure file is closed before uploading

3. **File too large**
   - Maximum size: 10MB
   - Check file size before uploading

4. **Missing required columns**
   - Ensure row 1 has: Rule Name, Condition(s), Action
   - Ensure all rows have data

---

### Issue 6: Rules show in UI but don't fire
```
Rules tab shows rules, but evaluation returns PENDING
```

**Solutions**:

1. **Rules not loaded into engine**
   - After upload, wait 2 seconds
   - Try uploading again
   - Check browser console for errors

2. **Fact properties don't match**
   - Review rule conditions
   - Verify input values meet conditions

3. **Action incomplete**
   - Ensure action sets loanStatus
   - Example action: 
   ```
   $loanApp.setLoanStatus("APPROVED");
   ```

---

### Issue 7: Web UI not loading
```
Cannot GET /
```

**Solutions**:

1. **Server not running**
   - Check console: Should say "started successfully"
   - Restart with: `gradle bootRun`

2. **Wrong URL**
   - Use: `http://localhost:8080` (not https)
   - Check port in `application.yml`

3. **Template files missing**
   - Verify `src/main/resources/templates/index.html` exists
   - Run: `gradle clean build`

---

### Issue 8: API returns 400 Bad Request
```json
{
  "success": false,
  "message": "..."
}
```

**Solutions**:

1. **Missing required fields**
   - Check all fields are present in JSON
   - Required: applicantName, age, salary, loanAmount, creditScore, employmentStatus

2. **Wrong data type**
   - age, salary, loanAmount, creditScore must be numbers
   - applicantName must be string
   - employmentStatus must be EMPLOYED, SELF_EMPLOYED, or UNEMPLOYED

3. **JSON syntax error**
   - Validate JSON at: https://jsonlint.com/
   - Check for missing commas, quotes

**Example correct JSON**:
```json
{
  "applicantName": "John",
  "age": 30,
  "salary": 50000,
  "loanAmount": 200000,
  "creditScore": 700,
  "employmentStatus": "EMPLOYED"
}
```

---

### Issue 9: Gradle build timeout
```
Gradle build takes too long
```

**Solutions**:

1. **First build is slow** (normal, downloads dependencies)
2. **Subsequent builds should be fast**
3. **Skip tests**:
   ```bash
   gradle build -x test
   ```

4. **Increase timeout**:
   ```bash
   gradle build --no-daemon
   ```

---

### Issue 10: Out of Memory error
```
java.lang.OutOfMemoryError: Heap space
```

**Solutions**:

```bash
# Increase heap size
export JAVA_OPTS="-Xmx1024m -Xms512m"
gradle bootRun

# Or edit in gradlew
applicationDefaultJvmArgs = ["-Xmx1024m", "-Xms512m"]
```

---

## 🔍 Debugging Tips

### Enable Debug Logging
Edit `application.yml`:
```yaml
logging:
  level:
    com.drools.excel: DEBUG
    org.drools: DEBUG
    org.kie: DEBUG
```

### Check Console Output
Watch for:
- Rule firing messages
- Compilation errors
- Stack traces

### Browser Developer Tools
**F12** → Console tab:
- Check for JavaScript errors
- Monitor Network requests
- See response payloads

### Test API with cURL
```bash
curl -v -X POST http://localhost:8080/api/v1/evaluate-loan \
  -H "Content-Type: application/json" \
  -d '{"applicantName":"Test","age":30,...}'
```

---

## 💡 Performance Optimization

### Rule Ordering
Put most likely rules first:
1. Specific rules (e.g., age 25-35 with high salary)
2. General rules (e.g., any salary > 50000)
3. Catch-all rules (rejection rules)

### Fact Properties
Only include fields you actually use in rules

### Rule Salience
Use salience to prioritize rules:
```drools
rule "Important Rule"
    salience 100  // Higher number = higher priority
    when
        ...
    then
        ...
end
```

---

## 📚 Learning Resources

### Recommended Reading
1. [Drools Official Documentation](https://www.drools.org/)
2. [Apache POI Guide](https://poi.apache.org/getting-started.html)
3. [Spring Boot Tutorials](https://spring.io/guides)

### Example DRL Rules to Study
See: `src/main/resources/rules/loan-rules.drl`

### Sample Code
See: `src/test/java/com/drools/excel/DroolsRuleEngineTest.java`

---

## 🚀 Next Steps After Learning

1. **Add Database**: Store evaluations in database
2. **Add Authentication**: Secure the API
3. **Add More Facts**: Extend LoanApplication
4. **Create More Rules**: Build complex logic
5. **Deploy to Cloud**: AWS, Azure, Google Cloud
6. **Build Dashboard**: Visualize evaluations

---

## 👥 Community & Support

- **Drools Community**: https://www.drools.org/community/get-help.html
- **Stack Overflow**: Tag `[drools]`
- **GitHub Issues**: Report bugs in the project

---

## ✅ Verification Checklist

After setup, verify:
- [ ] Java 11+ is installed
- [ ] Gradle build succeeds
- [ ] Application starts on port 8080
- [ ] Web UI loads at http://localhost:8080
- [ ] Sample data evaluates correctly
- [ ] Health endpoint works
- [ ] API endpoints respond
- [ ] Excel upload works (optional)

---

## 📞 Getting Help

1. **Check the logs** first
2. **Review QUICKSTART.md** for basic setup
3. **Check ARCHITECTURE.md** for design details
4. **Review README.md** for overview
5. **Check API.md** for endpoint details
6. **Review sample code** in src/

---

**Still stuck? Feel free to:**
- Re-read the documentation
- Check example code
- Review sample test cases
- Experiment with different inputs

Happy Learning! 🎓
