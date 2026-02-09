package com.car.service;

import java.util.ArrayList;
import com.car.model.Car;

public class CarService {
	private ArrayList<Car> cars = new ArrayList<>();

    public void addCar(Car car) {
        cars.add(car);
    }

    public void removeCar(String carId) {
        cars.removeIf(c -> c.getCarId().equals(carId));
    }

    public ArrayList<Car> listAvailableCars() {
        ArrayList<Car> list = new ArrayList<>();
        for (Car c : cars) {
            if (c.isAvailable()) list.add(c);
        }
        return list;
    }

    public Car getCarById(String carId) {
        for (Car c : cars) {
            if (c.getCarId().equals(carId)) return c;
        }
        return null;
    }

}
