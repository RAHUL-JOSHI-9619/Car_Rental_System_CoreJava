package com.car.service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;

import com.car.model.Car;
import com.car.model.Customer;
import com.car.model.RentalRecord;

public class RentalService {
	private ArrayList<RentalRecord> records = new ArrayList<>();
    private CarService carService;
    private CustomerService customerService;

    public RentalService(CarService carService, CustomerService customerService) {
        this.carService = carService;
        this.customerService = customerService;
    }

    public String rentCar(String carId, String customerId, LocalDate start, LocalDate end) {

        Car car = carService.getCarById(carId);
        Customer customer = customerService.getCustomerById(customerId);

        if (car == null || customer == null || !car.isAvailable()) {
            return "Car not available or invalid customer/car.";
        }

        long days = ChronoUnit.DAYS.between(start, end);
        if (days <= 0) days = 1;

        double amount = days * car.getRentPerDay();
        String recordId = "REC" + (records.size() + 1);

        RentalRecord record = new RentalRecord(recordId, carId, customerId, start, end, amount);
        records.add(record);

        car.setAvailable(false);

        return "Car rented successfully. Record ID: " + recordId + " | Amount: ₹" + amount;
    }

    public String returnCar(String recordId) {
        for (RentalRecord r : records) {
            if (r.getRecordId().equals(recordId)) {
                Car car = carService.getCarById(r.getCarId());
                if (car != null) car.setAvailable(true);
                return "Car returned successfully.";
            }
        }
        return "Invalid record ID.";
    }

    public ArrayList<RentalRecord> getAllRecords() {
        return records;
    }
}
