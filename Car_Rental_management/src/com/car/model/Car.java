package com.car.model;

public class Car {
	private String carId;
    private String brand;
    private String model;
    private double rentPerDay;
    private boolean available;

    public Car(String carId, String brand, String model, double rentPerDay) {
        this.carId = carId;
        this.brand = brand;
        this.model = model;
        this.rentPerDay = rentPerDay;
        this.available = true;
    }

    public String getCarId() {
        return carId;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public double getRentPerDay() {
        return rentPerDay;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    @Override
    public String toString() {
        return carId + " | " + brand + " " + model + " | ₹" + rentPerDay + "/day | Available: " + available;
    }
}
