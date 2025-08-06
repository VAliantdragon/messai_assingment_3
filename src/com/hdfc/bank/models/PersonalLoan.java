package com.hdfc.bank.models;

public class PersonalLoan extends Loan{

    private String purpose;

    public PersonalLoan(int loanId, String customerName, double loanAmount,String purpose) {
        super(loanId, customerName, loanAmount);
        this.purpose=purpose;
    }

    public double calculateEMI(){
        double principal = getLoanAmount();
        double annualInterestRate = 0.12;
        int tenureInYears = 5;
        double monthlyInterestRate = annualInterestRate / 12;
        int numberOfMonths = tenureInYears * 12;

        return (principal * monthlyInterestRate * Math.pow(1 + monthlyInterestRate, numberOfMonths))
                / (Math.pow(1 + monthlyInterestRate, numberOfMonths) - 1);
    }

    public  void applyInsurance(){
        System.out.println("Basic life insurance applied.");
    }

    public  void applyInsurance(int coverageAmount ){
    System.out.println("Life insurance applied with coverage of " + coverageAmount + " INR.");
}
    public void printDetails() {
        super.printDetails();
        System.out.println();
        System.out.println("Loan Purpose: " + this.purpose);
    }
}

