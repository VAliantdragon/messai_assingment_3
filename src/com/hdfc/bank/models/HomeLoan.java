package com.hdfc.bank.models;

public class HomeLoan extends Loan{

    private final String propertyAddress;

    public HomeLoan(int loanId, String customerName, double loanAmount, String propertyAddress) {
        super(loanId, customerName, loanAmount);
        this.propertyAddress = propertyAddress;
    }

    @Override
    public double calculateEMI() {
        double principal = getLoanAmount();
        double annualInterestRate = 0.10;
        int tenureInYears = 20;
        double monthlyInterestRate = annualInterestRate / 12;
        int numberOfMonths = tenureInYears * 12;

        return (principal * monthlyInterestRate * Math.pow(1 + monthlyInterestRate, numberOfMonths))
                / (Math.pow(1 + monthlyInterestRate, numberOfMonths) - 1);
    }

    @Override
    public void printDetails() {
        super.printDetails();
        System.out.println("Property Address: " + this.propertyAddress);
    }

    public void applyInsurance() {
        System.out.println("Standard home insurance applied.");
    }

    public void applyInsurance(boolean isFireProtectionIncluded) {
        System.out.println("Standard home insurance applied. Fire protection is "
                + (isFireProtectionIncluded ? "included." : "not included."));
    }

    public void printEMIDetails(Loan loan){
        System.out.println("\n--- Loan Details and EMI ---");
        System.out.println("Bank Name: " + Loan.BANK_NAME);
    }



}
