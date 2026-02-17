package com.drools.excel.model;

public class LoanApplication {
    private String applicantName;
    private int age;
    private double salary;
    private double loanAmount;
    private int creditScore;
    private String employmentStatus;
    private String loanStatus;
    private String approvalReason;

    public LoanApplication() {
    }

    public LoanApplication(String applicantName, int age, double salary, 
                          double loanAmount, int creditScore, String employmentStatus) {
        this.applicantName = applicantName;
        this.age = age;
        this.salary = salary;
        this.loanAmount = loanAmount;
        this.creditScore = creditScore;
        this.employmentStatus = employmentStatus;
        this.loanStatus = "PENDING";
    }

    // Getters and Setters
    public String getApplicantName() {
        return applicantName;
    }

    public void setApplicantName(String applicantName) {
        this.applicantName = applicantName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public double getLoanAmount() {
        return loanAmount;
    }

    public void setLoanAmount(double loanAmount) {
        this.loanAmount = loanAmount;
    }

    public int getCreditScore() {
        return creditScore;
    }

    public void setCreditScore(int creditScore) {
        this.creditScore = creditScore;
    }

    public String getEmploymentStatus() {
        return employmentStatus;
    }

    public void setEmploymentStatus(String employmentStatus) {
        this.employmentStatus = employmentStatus;
    }

    public String getLoanStatus() {
        return loanStatus;
    }

    public void setLoanStatus(String loanStatus) {
        this.loanStatus = loanStatus;
    }

    public String getApprovalReason() {
        return approvalReason;
    }

    public void setApprovalReason(String approvalReason) {
        this.approvalReason = approvalReason;
    }

    @Override
    public String toString() {
        return "LoanApplication{" +
                "applicantName='" + applicantName + '\'' +
                ", age=" + age +
                ", salary=" + salary +
                ", loanAmount=" + loanAmount +
                ", creditScore=" + creditScore +
                ", employmentStatus='" + employmentStatus + '\'' +
                ", loanStatus='" + loanStatus + '\'' +
                ", approvalReason='" + approvalReason + '\'' +
                '}';
    }
}
