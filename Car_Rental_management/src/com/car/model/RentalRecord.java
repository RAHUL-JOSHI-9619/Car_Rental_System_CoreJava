package com.car.model;

import java.time.LocalDate;

public class RentalRecord {
	private String recordId;
    private String carId;
    private String customerId;
    private LocalDate startDate;
    private LocalDate endDate;
    private double totalAmount;

    public RentalRecord(String recordId, String carId, String customerId,
                        LocalDate startDate, LocalDate endDate, double totalAmount) {
        this.recordId = recordId;
        this.carId = carId;
        this.customerId = customerId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.totalAmount = totalAmount;
    }

    public String getRecordId() {
        return recordId;
    }

    public String getCarId() {
        return carId;
    }

    @Override
    public String toString() {
        return recordId + " | Car: " + carId + " | Customer: " + customerId +
                " | From: " + startDate + " To: " + endDate + " | Amount: ₹" + totalAmount;
    }
}

