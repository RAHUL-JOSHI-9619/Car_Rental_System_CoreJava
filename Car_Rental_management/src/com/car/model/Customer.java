package com.car.model;

public class Customer {
	 private String customerId;
	    private String name;
	    private String phone;

	    public Customer(String customerId, String name, String phone) {
	        this.customerId = customerId;
	        this.name = name;
	        this.phone = phone;
	    }

	    public String getCustomerId() {
	        return customerId;
	    }

	    @Override
	    public String toString() {
	        return customerId + " | " + name + " | " + phone;
	    }
}
