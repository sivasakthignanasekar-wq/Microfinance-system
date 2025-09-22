package com.kce.microfinance.customer;

public class Customer {
	    private String id;
	    private String name;
	    private int age;

	    public Customer(String id, String name, int age) {
	        this.id = id;
	        this.name = name;
	        this.age = age;
	    }

	    public String getId() {
	    	return id; 
	    	}
	    public String getName() {
	    	return name; 
	    	}
	    public int getAge() {
	    	return age;
	    	}

	    public boolean isEligible() {
	        return age >= 18 && age <= 65;
	    }

	    @Override
	    public String toString() {
	        return id + " - " + name + " (" + age + " yrs)";
	    }
	}


