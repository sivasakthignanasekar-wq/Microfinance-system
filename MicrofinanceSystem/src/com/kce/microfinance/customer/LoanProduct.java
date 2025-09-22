package com.kce.microfinance.customer;

public class LoanProduct {
	 private String id;
	    private String name;
	    private double interestRate; 
	    private double maxAmount;
	    private int tenureMonths;

	    public LoanProduct(String id, String name, double interestRate, double maxAmount, int tenureMonths) {
	        this.id = id;
	        this.name = name;
	        this.interestRate = interestRate;
	        this.maxAmount = maxAmount;
	        this.tenureMonths = tenureMonths;
	    }

	    public String getId() {
	    	return id; 
	    	}
	    public String getName() {
	    	return name; 
	    	}
	    public double getInterestRate() {
	    	return interestRate; 
	    	}
	    public double getMaxAmount() {
	    	return maxAmount; 
	    	}
	    public int getTenureMonths() { 
	    	return tenureMonths; 
	    	}

	    @Override
	    public String toString() {
	        return id + " - " + name + " | Rate: " + interestRate + "% | Max: " + maxAmount;
	    }
}
