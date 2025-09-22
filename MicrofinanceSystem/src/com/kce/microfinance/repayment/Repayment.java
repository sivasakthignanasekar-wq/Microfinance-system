package com.kce.microfinance.repayment;

import java.time.LocalDate;

public class Repayment {
	 private double amountPaid;
	    private double principalPaid;
	    private double interestPaid;
	    private LocalDate date;
	    private boolean paid = false;
	    private double penalty = 0;

	    public Repayment(double amountPaid, double principalPaid, double interestPaid, LocalDate date) {
	        this.amountPaid = amountPaid;
	        this.principalPaid = principalPaid;
	        this.interestPaid = interestPaid;
	        this.date = date;
	    }

	    public void makePayment(boolean late, double penaltyAmount) {
	        paid = true;
	        if (late) penalty = penaltyAmount;
	        System.out.println("Payment of " + amountPaid + " done on " + LocalDate.now() + (late ? " (Late, penalty applied: "+penalty+")" : ""));
	    }

	    public double getAmountPaid() {
	    	return amountPaid + penalty; 
	    	}
	    public double getPrincipalPaid() {
	    	return principalPaid; 
	    	}
	    public double getInterestPaid() {
	    	return interestPaid; 
	    	}
	    public double getPenalty() { 
	    	return penalty; 
	    	}
	    public LocalDate getDate() {
	    	return date; 
	    	}
	    public boolean isPaid() { 
	    	return paid;
	    	}
}
