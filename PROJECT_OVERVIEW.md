# Project Overview

## 📦 Complete Project Structure

```
drools-excel/
│
├── 📄 README.md                          # Main project documentation
├── 📄 QUICKSTART.md                      # 5-minute getting started guide
├── 📄 ARCHITECTURE.md                    # Technical architecture details
├── 📄 API.md                             # REST API documentation
├── 📄 FAQ.md                             # Frequently asked questions
│
├── 📄 build.gradle                       # Gradle build configuration
├── 📄 settings.gradle                    # Gradle project settings
├── 📄 .gitignore                         # Git ignore patterns
│
├── 📄 Dockerfile                         # Docker configuration
├── 📄 docker-compose.yml                 # Docker Compose setup
├── 📄 postman-collection.json            # Postman API tests
│
├── 📄 startup.bat                        # Windows startup script
├── 📄 startup.sh                         # Linux/Mac startup script
├── 📄 setup-gradle.sh                    # Gradle wrapper setup
│
├── 📄 SAMPLE_RULES_TEMPLATE.csv          # Excel template (CSV format)
│
├── src/
│   ├── main/
│   │   ├── java/com/drools/excel/
│   │   │   ├── 📄 DroolsExcelApplication.java          # Main Spring Boot app
│   │   │   │
│   │   │   ├── model/
│   │   │   │   └── 📄 LoanApplication.java             # Fact object
│   │   │   │
│   │   │   ├── parser/
│   │   │   │   └── 📄 ExcelRuleParser.java             # Excel → DRL parser
│   │   │   │
│   │   │   ├── engine/
│   │   │   │   └── 📄 DroolsRuleEngine.java            # Rule execution engine
│   │   │   │
│   │   │   └── controller/
│   │   │       ├── 📄 LoanApplicationController.java    # Web UI endpoints
│   │   │       └── 📄 LoanEvaluationApiController.java  # REST API endpoints
│   │   │
│   │   └── resources/
│   │       ├── 📄 application.yml                       # Spring Boot config
│   │       │
│   │       ├── templates/
│   │       │   └── 📄 index.html                        # Web UI interface
│   │       │
│   │       ├── rules/
│   │       │   └── 📄 loan-rules.drl                    # Default Drools rules
│   │       │
│   │       └── excel/
│   │           └── (Excel files will be stored here)
│   │
│   └── test/
│       └── java/com/drools/excel/
│           └── 📄 DroolsRuleEngineTest.java             # Unit tests
│
├── gradle/
│   └── wrapper/
│       ├── gradle-wrapper.jar
│       ├── gradle-wrapper.properties
│       └── gradlew (or gradlew.bat)
│
└── build/ (generated during build)
    └── libs/
        └── drools-excel-1.0.0.jar       # Built application JAR
```

## 🎯 Key Files Explained

### Core Application Files

#### 1. **DroolsExcelApplication.java**
- Entry point of the Spring Boot application
- Initializes the Drools rule engine
- Creates the main application context

#### 2. **LoanApplication.java**
- POJO representing a loan application
- Properties: name, age, salary, creditScore, etc.
- This is the "Fact" that Drools rules evaluate

#### 3. **DroolsRuleEngine.java**
- Core rule engine
- Loads and manages Drools rules
- Executes rules on facts
- Manages KIE sessions and containers

#### 4. **ExcelRuleParser.java**
- Parses Excel files
- Converts Excel data to DRL format
- Validates and generates rule strings

### Web Interface Files

#### 5. **index.html**
- Interactive web UI
- Form for loan applications
- File upload for Excel rules
- Results display
- Rule viewer

#### 6. **LoanApplicationController.java**
- Web controller for UI requests
- Handles file uploads
- Manages web endpoints

#### 7. **LoanEvaluationApiController.java**
- REST API controller
- Provides programmatic access
- Health check endpoint

### Configuration Files

#### 8. **build.gradle**
- Defines all dependencies
- Gradle plugins configuration
- Build tasks

#### 9. **application.yml**
- Spring Boot configuration
- Server port settings
- Logging configuration
- File upload limits

#### 10. **loan-rules.drl**
- Default Drools rules
- Learning examples
- Can be overridden by Excel uploads

## 📊 Technology Stack

```
┌─────────────────────────────────────┐
│      Frontend (Web Browser)         │
│  HTML5 + CSS3 + JavaScript         │
└─────────────────────────────────────┘
              ↓ HTTP/REST
┌─────────────────────────────────────┐
│     Spring Boot Web Framework       │
│     (Controller + REST API)         │
└─────────────────────────────────────┘
              ↓
┌─────────────────────────────────────┐
│      Service Layer                  │
│  ├─ Drools Rule Engine             │
│  ├─ Excel Parser                   │
│  └─ Business Logic                 │
└─────────────────────────────────────┘
              ↓
┌─────────────────────────────────────┐
│      Rule Engine (Drools 7.73)     │
│  ├─ KIE Services                   │
│  ├─ Rule Compiler                  │
│  └─ Session Manager                │
└─────────────────────────────────────┘
              ↓
┌─────────────────────────────────────┐
│      Fact Processing                │
│  ├─ Condition Matching             │
│  ├─ Rule Firing                    │
│  └─ Fact Modification              │
└─────────────────────────────────────┘
```

## 🔄 Data Flow Diagram

```
User Interface (Web Browser)
        ↓
        ├─→ Upload Excel File
        │       ↓
        │   ExcelRuleParser
        │       ↓
        │   DRL Generation
        │       ↓
        │   DroolsRuleEngine.loadRulesFromDRL()
        │
        ├─→ Enter Loan Application
        │       ↓
        │   Create LoanApplication Object
        │       ↓
        │   REST API / Web Endpoint
        │       ↓
        │   DroolsRuleEngine.evaluate()
        │       ↓
        │   Insert Fact into KIE Session
        │       ↓
        │   Rule Matching & Firing
        │       ↓
        │   Fact Modification
        │       ↓
        │   Results Returned
        │       ↓
        │   Display in UI
```

## 📈 Component Interaction

```
┌──────────────────┐
│   Web Browser    │
│   (index.html)   │
└────────┬─────────┘
         │
         │ HTTP Requests
         ↓
┌──────────────────────────────────────┐
│ Spring Boot Application (Port 8080)  │
│  ┌────────────────────────────────┐  │
│  │ RequestMapping Controllers    │  │
│  │ - /                           │  │
│  │ - /api/upload-excel          │  │
│  │ - /api/evaluate              │  │
│  │ - /api/v1/evaluate-loan      │  │
│  └────────┬───────────────────────┘  │
│           │                          │
│           ↓                          │
│  ┌────────────────────────────────┐  │
│  │   Service Layer               │  │
│  │ ┌──────────────────────────┐   │  │
│  │ │ ExcelRuleParser          │   │  │
│  │ │ └─→ DRL Conversion       │   │  │
│  │ └──────────────────────────┘   │  │
│  │                                │  │
│  │ ┌──────────────────────────┐   │  │
│  │ │ DroolsRuleEngine         │   │  │
│  │ │ ├─ loadRulesFromDRL()   │   │  │
│  │ │ └─ evaluate()            │   │  │
│  │ └──────────────────────────┘   │  │
│  └────────┬───────────────────────┘  │
│           │                          │
│           ↓                          │
│  ┌────────────────────────────────┐  │
│  │ Drools Rule Engine             │  │
│  │ ├─ KIE Services               │  │
│  │ ├─ KIE Container              │  │
│  │ ├─ KIE Session                │  │
│  │ └─ Rule Matching              │  │
│  └────────────────────────────────┘  │
└──────────────────────────────────────┘
```

## 🚀 Execution Flow

```
1. APPLICATION START
   ↓
2. SPRING BOOT INITIALIZATION
   ├─ Load application.yml
   ├─ Initialize Drools Rule Engine
   └─ Register Controllers
   ↓
3. WEB UI LOADS
   ├─ User accesses http://localhost:8080
   ├─ index.html served
   └─ JavaScript loaded
   ↓
4. USER ACTION: Upload Excel or Enter Loan Data
   ├─ Option A: Upload Excel
   │  ├─ POST /api/upload-excel
   │  ├─ ExcelRuleParser.parseExcelRules()
   │  ├─ Generate DRL
   │  ├─ DroolsRuleEngine.loadRulesFromDRL()
   │  └─ Rules loaded and ready
   │
   └─ Option B: Evaluate Loan
      ├─ POST /api/evaluate or /api/v1/evaluate-loan
      ├─ Create LoanApplication object
      ├─ DroolsRuleEngine.evaluateLoanApplication()
      ├─ Insert fact into KIE Session
      ├─ fireAllRules()
      ├─ Rules match and fire
      ├─ Fact properties modified
      ├─ Dispose session
      └─ Return result
   ↓
5. DISPLAY RESULTS
   ├─ Status (APPROVED / REJECTED)
   ├─ Approval Reason
   └─ Application Details
```

## 📋 Class Relationships

```
DroolsExcelApplication (Spring Boot Main)
        ↓
    creates
        ↓
  ┌─────────────────────┐
  │ DroolsRuleEngine    │
  │                     │
  │ - KIE Services      │ ←────┐
  │ - KIE Container     │      │
  │ - KIE Session       │      │
  └──────────┬──────────┘      │
             │                 │
        uses                   │
             ↓                 │
  ┌──────────────────────────┐ │
  │ LoanApplication (Fact)   │ │
  │                          │ |
  │ - applicantName          │ │
  │ - age                    │ │
  │ - salary                 | │
  │ - creditScore            │ │
  │ - loanStatus (modified)  │ │
  └──────────────────────────┘ │
                               │
              used by           │
  ┌──────────────────────────┐ │
  │ ExcelRuleParser          │ │
  │                          │ │
  │ - parseExcelRules()      │ │
  │ - generateRule()         │ │
  │ - buildCondition()       │ │
  └──────────────────────────┘ │
                               │
        generates DRL           │
        string that matches    │
        LoanApplication        │
        properties ────────────┘
```

## 🎓 Learning Path Through Code

**Week 1: Understand the Basics**
1. Read README.md
2. Run QUICKSTART.md
3. Play with sample data in UI
4. Review loan-rules.drl

**Week 2: Deep Dive**
1. Study LoanApplication.java
2. Study DroolsRuleEngine.java
3. Review controller code
4. Understand HTML UI

**Week 3: Advanced**
1. Study ExcelRuleParser.java
2. Create custom Excel rules
3. Modify and extend rules
4. Test API endpoints

**Week 4: Extension**
1. Add new fact properties
2. Create complex rules
3. Deploy application
4. Build real use cases

## 📞 File Dependencies

```
index.html
    ↓
    ├─ LoanApplicationController
    │   ├─ DroolsRuleEngine
    │   │   └─ DRL Rules
    │   └─ ExcelRuleParser
    │
    └─ LoanEvaluationApiController
        └─ DroolsRuleEngine

Application.yml
    └─ Spring Boot Configuration

Test Files
    └─ DroolsRuleEngineTest
        └─ DroolsRuleEngine
            ├─ LoanApplication
            └─ DRL Rules
```

## 🔗 Important Connections

1. **Spring Boot** ↔ **Drools**: Via DroolsRuleEngine bean
2. **Web UI** ↔ **Controllers**: REST endpoints
3. **Controllers** ↔ **Engine**: Business logic
4. **Engine** ↔ **Rules**: DRL compilation
5. **Rules** ↔ **Facts**: Pattern matching

---

**Next Steps:**
- Read [QUICKSTART.md](QUICKSTART.md) to get started
- Review [API.md](API.md) for endpoint details
- Check [ARCHITECTURE.md](ARCHITECTURE.md) for technical details
- View [FAQ.md](FAQ.md) for troubleshooting

Happy Learning! 🚀
