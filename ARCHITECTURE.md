# Architecture & Configuration Guide

## 🏗️ System Architecture

```
┌─────────────────────────────────────────────────────────────────┐
│                         Web Browser                              │
│                      (HTML5 + JavaScript)                        │
└────────────────────────────┬────────────────────────────────────┘
                             │
                  HTTP/REST API Calls
                             │
┌────────────────────────────▼────────────────────────────────────┐
│                    Spring Boot Server                            │
│                    (Port 8080)                                   │
└────────────────────────────┬────────────────────────────────────┘
                             │
         ┌────────────────────┼────────────────┐
         │                    │                │
    ┌────▼────┐    ┌─────────▼──────┐  ┌─────▼──────┐
    │  Static │    │  Controllers   │  │   Filters  │
    │  Files  │    │  (REST & Web)  │  │ (CORS, etc)│
    └─────────┘    └─────────┬──────┘  └────────────┘
                             │
         ┌───────────────────┼───────────────────┐
         │                   │                   │
    ┌────▼──────┐   ┌────────▼────────┐  ┌─────▼──────┐
    │   Excel   │   │  Drools Rule    │  │  Sample    │
    │   Parser  │   │  Engine         │  │  Data      │
    └────┬──────┘   └────────┬────────┘  └────────────┘
         │                   │
         │          ┌────────▼────────┐
         │          │   Kie Session   │
         │          │   (Drools Core) │
         │          └────────┬────────┘
         │                   │
    ┌────▼───────────────────▼────────┐
    │     Loan Application Facts       │
    │   (Conditional Matching &       │
    │     Rule Firing)                │
    └─────────────────────────────────┘
```

## 📦 Dependencies Overview

### Drools Components
- **drools-core**: The core rule engine
- **drools-compiler**: Compiles DRL files to Java classes
- **drools-decisiontables**: Handles decision table format
- **kie-api**: KIE (Knowledge Is Everything) API

### Spring Boot
- **spring-boot-starter-web**: Web framework
- **spring-boot-starter-thymeleaf**: Template engine

### Excel Processing
- **poi**: Apache POI - Excel file reading
- **poi-ooxml**: Support for .xlsx format

### Logging
- **slf4j**: Logging facade
- **logback**: Logging implementation

## 🔄 Data Flow

### 1. Excel Upload Flow
```
User File
    ↓
MultipartFile
    ↓
ExcelRuleParser.parseExcelRules()
    ↓
DRL String Generation
    ↓
DroolsRuleEngine.loadRulesFromDRL()
    ↓
KIE Builder (compile DRL)
    ↓
KIE Container (holds compiled rules)
    ↓
Ready for Evaluation
```

### 2. Loan Evaluation Flow
```
Loan Form Input / API Request
    ↓
LoanApplication Object Creation
    ↓
DroolsRuleEngine.evaluateLoanApplication()
    ↓
Insert Fact into KIE Session
    ↓
Rule Engine Matching
    ↓
Rule Firing (executing actions)
    ↓
Fact Modification (status, reason)
    ↓
Result Return to UI
```

### 3. Rule Matching Process
```
LoanApplication Fact
    ↓
Pattern Matching (when conditions)
    ↓
Check salary >= 100000 AND creditScore > 700?
    ↓ YES (Condition Match)
Execute Actions (then block)
    ↓
Modify Loan Status to "APPROVED"
    ↓
Set Approval Reason
```

## 🔧 Configuration Files

### `application.yml`
Controls the Spring Boot application behavior:
- Server port (default: 8080)
- Logging levels
- File upload limits (10MB max)
- Thymeleaf cache settings

### `build.gradle`
Defines project dependencies and build process:
- Java version (11)
- All library versions
- Build plugins
- Task configuration

### `settings.gradle`
Root project settings:
- Project name
- Module configuration

## 📋 Code Components

### DroolsRuleEngine
**Purpose**: Central rule execution engine
**Key Methods**:
- `initializeKieContainer()`: Sets up Drools environment
- `loadRulesFromDRL()`: Dynamically loads rules
- `evaluateLoanApplication()`: Executes rules on a fact

### ExcelRuleParser
**Purpose**: Converts Excel data to DRL rules
**Key Methods**:
- `parseExcelRules()`: Main parsing entry point
- `generateRule()`: Creates DRL rule string
- `buildCondition()`: Converts Excel cell to DRL condition

### LoanApplication
**Purpose**: Fact object for rule evaluation
**Properties**:
- applicantName, age, salary
- loanAmount, creditScore, employmentStatus
- loanStatus, approvalReason

### Controllers
**LoanApplicationController**: Web UI and file upload
**LoanEvaluationApiController**: REST API endpoints

## 🎯 Key Patterns Used

### 1. Adapter Pattern
ExcelRuleParser adapts Excel format → DRL format

### 2. Singleton Pattern
DroolsRuleEngine manages single KIE Container

### 3. MVC Pattern
Spring Boot controllers + Thymeleaf templates

### 4. Facade Pattern
DroolsRuleEngine provides simple interface to complex Drools API

## 🔐 Security Considerations

Current implementation (Learning Edition):
- File upload size limited to 10MB
- No authentication required
- CORS enabled for all origins
- Input validation on numeric fields

For Production:
- Add Spring Security
- Implement file type validation
- Add rate limiting
- Validate rule syntax before loading
- Add audit logging

## 📊 Performance Considerations

### Rule Matching
- Linear scan through rules (sequential)
- Time complexity: O(n) where n = number of rules
- For small datasets (<1000 rules), performance is excellent

### Optimization Tips
1. Order rules by most likely to match first
2. Use specific conditions before general ones
3. Avoid complex nested conditions
4. Consider rule partition by category

### Scalability
- Current: Suitable for 10-100 concurrent evaluations
- Horizontal scaling: Requires stateless session management
- Database integration: Replace in-memory evaluation

## 🧪 Testing Strategy

### Unit Tests (DroolsRuleEngineTest)
- Test individual rule firing
- Validate fact properties after evaluation
- Check multiple application scenarios

### Manual Testing
- Use UI to test different scenarios
- Upload custom Excel files
- Monitor console output for rule firing

### Integration Testing
- Test API endpoints directly
- Verify file upload and parsing
- Check end-to-end evaluation

## 🚀 Deployment Options

### Development
```bash
gradle bootRun
```
- Auto-reload on code changes
- Full debug output
- Fast startup

### Production (JAR)
```bash
gradle bootJar
java -jar build/libs/drools-excel-1.0.0.jar
```

### Docker
```dockerfile
FROM openjdk:11
COPY build/libs/drools-excel-1.0.0.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]
```

## 🔍 Debugging

### Enable Debug Logging
In `application.yml`:
```yaml
logging:
  level:
    com.drools.excel: DEBUG
    org.drools: DEBUG
```

### Browser Console
- Open DevTools (F12)
- Monitor Network tab for API calls
- Check Console for JavaScript errors

### Application Logs
- Check boot startup logs
- Look for rule firing messages
- Verify compilation errors

## 📚 Extension Points

### Add New Rule Type
1. Extend LoanApplication with new properties
2. Create new DRL rules using new properties
3. Update UI form to capture new data

### Add Database
1. Add Spring Data JPA dependency
2. Convert LoanApplication to entity
3. Create repository interface
4. Update controller to save evaluations

### Add Authentication
1. Add Spring Security dependency
2. Configure security rules
3. Add login form
4. Protect API endpoints

## 🎓 Learning Path

Week 1: Basics
- Understand DRL syntax
- Run sample rules
- Test with sample data

Week 2: Integration
- Parse Excel files
- Generate dynamic rules
- Test rule loading

Week 3: Advanced
- Create custom rules
- Modify UI
- Deploy application

## 📞 Troubleshooting Guide

### Rule Not Firing
1. Check console output for compilation errors
2. Verify fact properties match rule conditions
3. Review DRL syntax

### Build Fails
1. Run `gradle clean`
2. Update Gradle: `gradle wrapper --gradle-version 7.4.2`
3. Check Java version

### Port Already in Use
1. Find process: `lsof -i :8080` (Mac/Linux)
2. Kill process or use different port in `application.yml`

---

Happy Learning! 🚀
