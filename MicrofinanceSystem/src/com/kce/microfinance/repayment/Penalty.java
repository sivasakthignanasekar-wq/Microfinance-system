package com.kce.microfinance.repayment;

import java.time.LocalDate;

public class Penalty {
	private double amount;
    private String reason;
    private LocalDate date;

    public Penalty(double amount, String reason) {
        this.amount = amount;
        this.reason = reason;
        this.date = LocalDate.now();
    }

    public void applyPenalty() {
        System.out.println("Penalty applied: " + amount + " for " + reason);
    }
}
