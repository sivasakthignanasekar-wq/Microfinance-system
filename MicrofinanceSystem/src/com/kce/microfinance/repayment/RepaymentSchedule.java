package com.kce.microfinance.repayment;

import java.time.LocalDate;

import com.kce.microfinance.customer.*;

public class RepaymentSchedule {
	 private Loan loan;
	    private double outstandingBalance;
	    private double totalPenalties;
	    private LocalDate nextEMIDate;

	    public RepaymentSchedule(Loan loan) {
	        this.loan = loan;
	        this.outstandingBalance = loan.getPrincipal();
	        this.totalPenalties = 0;
	        this.nextEMIDate = LocalDate.now().plusMonths(1);
	    }

	    public void showSchedule() {
	        System.out.println(" Amortization Schedule ");
	        System.out.println("Installment\tDue Date\tEMI\tPrincipal\tInterest");

	        int months = loan.getProduct().getTenureMonths();
	        double principal = loan.getPrincipal();
	        double emi = principal / months;
	        double interest = principal * loan.getProduct().getInterestRate() / 100 / months;

	        LocalDate dueDate = LocalDate.now().plusMonths(1);
	        for (int i = 1; i <= months; i++) {
	            System.out.printf("%d\t\t%s\t%.2f\t%.2f\t%.2f%n", i, dueDate, emi + interest, emi, interest);
	            dueDate = dueDate.plusMonths(1);
	        }

	        System.out.printf("Outstanding Balance (Before Payments): %.2f%n", outstandingBalance);
	    }

	    public double getOutstandingBalance() { return outstandingBalance; }
	    public double getTotalPenalties() { return totalPenalties; }
	    public LocalDate getNextEMIDate() { return nextEMIDate; }

	    public void makePayment(double emi, double principalPaid, double interestPaid, double penalty) {
	        outstandingBalance -= principalPaid;
	        totalPenalties += penalty;
	        nextEMIDate = nextEMIDate.plusMonths(1);

	        System.out.printf("Payment of %.2f done on %s%n", emi + penalty, LocalDate.now());
	        System.out.println("\n--- Repayment Receipt ---");
	        System.out.println("Customer: " + loan.getCustomer().getName());
	        System.out.println("Loan ID: " + loan.getId());
	        System.out.println("Date: " + LocalDate.now());
	        System.out.printf("EMI Paid: %.2f%n", emi);
	        System.out.printf("Principal Paid: %.2f%n", principalPaid);
	        System.out.printf("Interest Paid: %.2f%n", interestPaid);
	        System.out.printf("Penalty Applied: %.2f%n", penalty);
	        System.out.printf("Outstanding Balance: %.2f%n", outstandingBalance);

	        if (outstandingBalance <= 0) {
	            loan.setStatus("CLOSED");
	        }
	    }
}
