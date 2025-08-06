package com.hdfc.bank.services;

import com.hdfc.bank.models.HomeLoan;
import com.hdfc.bank.models.Loan;
import com.hdfc.bank.models.PersonalLoan;

public class LoanServices {

    public void printEMIDetails(Loan loan) {
        System.out.println("\n--- Loan Details and EMI ---");
        System.out.println("Bank Name: " + Loan.BANK_NAME);
        loan.printDetails();

        if (loan instanceof HomeLoan homeLoan) {
            homeLoan.applyInsurance(true);
        } else if (loan instanceof PersonalLoan personalLoan) {
            personalLoan.applyInsurance((int) 500000.0);
        }

        double emi = loan.calculateEMI();
        System.out.println("Calculated EMI: " + String.format("%.2f", emi));
    }
}
