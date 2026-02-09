package com.car.service;

import java.util.ArrayList;
import com.car.model.Customer;

public class CustomerService {
  
	 private ArrayList<Customer> customers = new ArrayList<>();

	    public void addCustomer(Customer c) {
	        customers.add(c);
	    }

	    public Customer getCustomerById(String id) {
	        for (Customer c : customers) {
	            if (c.getCustomerId().equals(id)) return c;
	        }
	        return null;
	    }

	    public ArrayList<Customer> listCustomers() {
	        return customers;
	    }
}
