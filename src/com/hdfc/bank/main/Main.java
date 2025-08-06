package com.hdfc.bank.main;

import com.hdfc.bank.models.HomeLoan;
import com.hdfc.bank.models.Loan;
import com.hdfc.bank.models.PersonalLoan;
import com.hdfc.bank.services.LoanServices;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Loan> loans = new ArrayList<>();
        loans.add(new HomeLoan(101, "rahul", 2500000.0, "Plot No. 123, Mumbai"));
        loans.add(new PersonalLoan(102, "Amit", 500000.0,"wedding"));
        loans.add(new HomeLoan(103, "Priya", 5000000.0, "Apartment 5B, Delhi"));

        LoanServices loanService = new LoanServices();

        for (Loan loan : loans) {
            loanService.printEMIDetails(loan);
        }

        // Explicitly calling toString() on an object.
        System.out.println("\n--- Explicit toString() Call ---");
        Loan aLoan = loans.get(0);
        System.out.println(aLoan.toString());

        // Implicitly calling toString() on an object.
        System.out.println("\n--- Implicit toString() Call ---");
        System.out.println("Loan object representation: " + aLoan);
    }
}
