package com.hdfc.bank.models;

public abstract class Loan {

    private final int loanId ;
    protected String customerName;
    private final double loanAmount ;
    public static final String BANK_NAME = "HDFC Life";

    public Loan(int loanId, String customerName, double loanAmount) {
        this.loanId = loanId;
        this.customerName = customerName;
        this.loanAmount = loanAmount;
    }

    public abstract double calculateEMI();

    public void printDetails() {
        System.out.println("Loan ID: " + this.loanId + " | Customer: " + this.customerName + " | Loan Amount: " + this.loanAmount + " " + BANK_NAME );
    }

    public int getLoanId() {
        return loanId;
    }

    public double getLoanAmount() {
        return loanAmount;
    }

    @Override
    public String toString() {
        return "Loan [loanId=" + this.loanId + ", customerName=" + this.customerName + ", loanAmount=" + this.loanAmount + "]";
    }
}
