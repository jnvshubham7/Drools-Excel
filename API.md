# REST API Documentation

## Base URL
```
http://localhost:8080
```

## Endpoints

### 1. Health Check
**Endpoint**: `GET /api/v1/health`

**Description**: Check if the application is running

**Response**:
```json
{
  "status": "UP",
  "message": "Drools Excel Learning Application is running",
  "version": "1.0.0"
}
```

**Example**:
```bash
curl http://localhost:8080/api/v1/health
```

---

### 2. Evaluate Loan (REST API)
**Endpoint**: `POST /api/v1/evaluate-loan`

**Description**: Evaluate a loan application using Drools rules

**Request Headers**:
```
Content-Type: application/json
```

**Request Body**:
```json
{
  "applicantName": "John Doe",
  "age": 35,
  "salary": 120000,
  "loanAmount": 350000,
  "creditScore": 750,
  "employmentStatus": "EMPLOYED"
}
```

**Response**:
```json
{
  "success": true,
  "data": {
    "applicantName": "John Doe",
    "age": 35,
    "salary": 120000,
    "loanAmount": 350000,
    "creditScore": 750,
    "employmentStatus": "EMPLOYED",
    "loanStatus": "APPROVED",
    "approvalReason": "High salary and excellent credit score"
  }
}
```

**Example**:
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

---

### 3. Evaluate Loan (Web Form)
**Endpoint**: `POST /api/evaluate`

**Description**: Evaluate a loan application from web UI

**Request Headers**:
```
Content-Type: application/json
```

**Request Body**: Same as above

**Response**: Same as above

---

### 4. Upload Excel Rules
**Endpoint**: `POST /api/upload-excel`

**Description**: Upload an Excel file with rules that will be parsed and loaded

**Request Headers**:
```
Content-Type: multipart/form-data
```

**Form Parameters**:
- `file`: Excel file (.xlsx)

**Response**:
```json
{
  "success": true,
  "message": "Excel file processed successfully",
  "rulesGenerated": 5,
  "rules": "package com.drools.excel.rules\n... DRL content ..."
}
```

**Example**:
```bash
curl -X POST http://localhost:8080/api/upload-excel \
  -F "file=@/path/to/rules.xlsx"
```

---

### 5. Get Sample Applications
**Endpoint**: `GET /api/sample-applications`

**Description**: Get a list of sample loan applications for testing

**Response**:
```json
[
  {
    "applicantName": "John Doe",
    "age": 35,
    "salary": 120000,
    "loanAmount": 350000,
    "creditScore": 750,
    "employmentStatus": "EMPLOYED",
    "loanStatus": "PENDING",
    "approvalReason": null
  },
  ...
]
```

**Example**:
```bash
curl http://localhost:8080/api/sample-applications
```

---

### 6. Get Current Rules
**Endpoint**: `GET /api/rules`

**Description**: Get the currently loaded DRL rules

**Response**:
```json
{
  "rules": "package com.drools.excel.rules\n... DRL content ...",
  "hasRules": true
}
```

**Example**:
```bash
curl http://localhost:8080/api/rules
```

---

## Error Responses

### Validation Error
```json
{
  "success": false,
  "message": "Error message describing what went wrong"
}
```

### File Upload Error
```json
{
  "success": false,
  "message": "Error processing Excel file: Details about the error"
}
```

### Server Error (500)
```json
{
  "success": false,
  "message": "Internal server error"
}
```

---

## Request/Response Examples

### Example 1: Basic Approval
```bash
REQUEST:
POST /api/v1/evaluate-loan HTTP/1.1
Content-Type: application/json

{
  "applicantName": "Alice Brown",
  "age": 26,
  "salary": 65000,
  "loanAmount": 200000,
  "creditScore": 720,
  "employmentStatus": "EMPLOYED"
}

RESPONSE (200 OK):
{
  "success": true,
  "data": {
    "applicantName": "Alice Brown",
    "age": 26,
    "salary": 65000,
    "loanAmount": 200000,
    "creditScore": 720,
    "employmentStatus": "EMPLOYED",
    "loanStatus": "APPROVED",
    "approvalReason": "Young professional with stable income and good credit"
  }
}
```

### Example 2: Rejection
```bash
REQUEST:
POST /api/v1/evaluate-loan HTTP/1.1
Content-Type: application/json

{
  "applicantName": "Bob Johnson",
  "age": 45,
  "salary": 45000,
  "loanAmount": 200000,
  "creditScore": 580,
  "employmentStatus": "UNEMPLOYED"
}

RESPONSE (200 OK):
{
  "success": true,
  "data": {
    "applicantName": "Bob Johnson",
    "age": 45,
    "salary": 45000,
    "loanAmount": 200000,
    "creditScore": 580,
    "employmentStatus": "UNEMPLOYED",
    "loanStatus": "REJECTED",
    "approvalReason": "Credit score is too low for approval"
  }
}
```

---

## Client Code Examples

### JavaScript (Fetch)
```javascript
const evaluateLoan = async (loanData) => {
  const response = await fetch('http://localhost:8080/api/v1/evaluate-loan', {
    method: 'POST',
    headers: {
      'Content-Type': 'application/json'
    },
    body: JSON.stringify(loanData)
  });
  
  const result = await response.json();
  console.log('Loan Status:', result.data.loanStatus);
  return result;
};

// Usage
evaluateLoan({
  applicantName: "Jane Doe",
  age: 30,
  salary: 85000,
  loanAmount: 250000,
  creditScore: 710,
  employmentStatus: "EMPLOYED"
});
```

### Python (Requests)
```python
import requests
import json

def evaluate_loan(loan_data):
    url = 'http://localhost:8080/api/v1/evaluate-loan'
    headers = {'Content-Type': 'application/json'}
    
    response = requests.post(url, headers=headers, json=loan_data)
    result = response.json()
    
    print(f"Loan Status: {result['data']['loanStatus']}")
    print(f"Reason: {result['data']['approvalReason']}")
    return result

# Usage
loan_data = {
    "applicantName": "Jane Doe",
    "age": 30,
    "salary": 85000,
    "loanAmount": 250000,
    "creditScore": 710,
    "employmentStatus": "EMPLOYED"
}

evaluate_loan(loan_data)
```

### Java (HttpClient)
```java
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import com.fasterxml.jackson.databind.ObjectMapper;

public class LoanEvaluationClient {
    public static void evaluateLoan(LoanApplication loan) throws Exception {
        HttpClient client = HttpClient.newHttpClient();
        
        ObjectMapper mapper = new ObjectMapper();
        String jsonBody = mapper.writeValueAsString(loan);
        
        HttpRequest request = HttpRequest.newBuilder()
            .uri(new URI("http://localhost:8080/api/v1/evaluate-loan"))
            .header("Content-Type", "application/json")
            .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
            .build();
        
        HttpResponse<String> response = client.send(request, 
            HttpResponse.BodyHandlers.ofString());
        
        System.out.println("Response: " + response.body());
    }
}
```

---

## Rate Limiting & Best Practices

### Recommended Practices
1. **Batch Processing**: Process multiple applications efficiently
2. **Caching**: Cache rule compilations
3. **Error Handling**: Implement proper error handling
4. **Logging**: Log all evaluations for audit

### Performance Tips
1. Keep loan object creation to minimum
2. Reuse HTTP connections
3. Use connection pooling
4. Implement request timeouts

### Example Batch Evaluation
```javascript
const batchEvaluate = async (applications) => {
  const results = [];
  for (const app of applications) {
    const result = await evaluateLoan(app);
    results.push(result);
  }
  return results;
};
```

---

## Testing with cURL

### Test 1: Health Check
```bash
curl -i http://localhost:8080/api/v1/health
```

### Test 2: Upload Rules
```bash
curl -i -X POST http://localhost:8080/api/upload-excel \
  -F "file=@rules.xlsx"
```

### Test 3: Evaluate Loan
```bash
curl -i -X POST http://localhost:8080/api/v1/evaluate-loan \
  -H "Content-Type: application/json" \
  -d '{
    "applicantName": "Test User",
    "age": 30,
    "salary": 100000,
    "loanAmount": 300000,
    "creditScore": 750,
    "employmentStatus": "EMPLOYED"
  }'
```

### Test 4: Get Sample Applications
```bash
curl -i http://localhost:8080/api/sample-applications | jq
```

---

## Postman Collection

You can import a Postman collection for easy testing. See `postman-collection.json` in the project root.

Or manually create requests for all endpoints listed above.

---

## Error Codes

| Code | Description |
|------|-------------|
| 200 | Success |
| 400 | Bad Request (validation error) |
| 500 | Internal Server Error |
| 503 | Service Unavailable |

---

**Happy Testing!** 🚀
