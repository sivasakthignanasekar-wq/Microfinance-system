package com.kce.microfinance.customer;

	import java.time.LocalDate;
	import loan.Loan;

	public class Disbursement {
	    private Loan loan;
	    private double amount;
	    private LocalDate date;

	    public Disbursement(Loan loan, double amount, LocalDate date) {
	        this.loan = loan;
	        this.amount = amount;
	        this.date = date;
	    }
	}

