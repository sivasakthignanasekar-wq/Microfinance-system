package com.kce.microfinance.customer;

import com.kce.microfinance.customer.*;
import com.kce.microfinance.customer.LoanProduct;
import com.kce.microfinance.repayment.RepaymentSchedule;

public class Loan {
	 private String id;
	    private Customer customer;
	    private LoanProduct product;
	    private double principal;
	    private String status;
	    private RepaymentSchedule schedule;

	    public Loan(String id, Customer customer, LoanProduct product, double principal) {
	        this.id = id;
	        this.customer = customer;
	        this.product = product;
	        this.principal = principal;
	        this.status = "APPROVED";
	    }

	    public String getId() {
	    	return id; 
	    	}
	    public Customer getCustomer() {
	    	return customer;
	    	}
	    public LoanProduct getProduct() { 
	    	return product; 
	    	}
	    public double getPrincipal() {
	    	return principal; 
	    	}
	    public String getStatus() {
	    	return status; 
	    	}
	    public void setStatus(String status) {
	    	this.status = status; 
	    	}

	    public void disburseLoan() {
	        this.schedule = new RepaymentSchedule(this);
	        this.status = "ACTIVE";
	        System.out.println("Loan disbursed successfully!");
	        schedule.showSchedule();
	    }

	    public RepaymentSchedule getSchedule() {
	    	return schedule;
	    	}
}
