package com.car.main;

import java.time.LocalDate;
import java.util.Scanner;

import com.car.model.Car;
import com.car.model.Customer;
import com.car.service.CarService;
import com.car.service.CustomerService;
import com.car.service.RentalService;


public class CarRentalCompany {

	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);

	        CarService carService = new CarService();
	        CustomerService customerService = new CustomerService();
	        RentalService rentalService = new RentalService(carService, customerService);

	        while (true) {
	            System.out.println("\n==== CAR RENTAL SYSTEM ====");
	            System.out.println("1. Add Car");
	            System.out.println("2. List Available Cars");
	            System.out.println("3. Add Customer");
	            System.out.println("4. Rent Car");
	            System.out.println("5. Return Car");
	            System.out.println("6. View Rental Records");
	            System.out.println("7. Exit");
	            System.out.print("Enter choice: ");
	            int ch = sc.nextInt();
	            sc.nextLine();

	            switch (ch) {

	                case 1:
	                    System.out.print("Car ID: ");
	                    String cid = sc.nextLine();
	                    System.out.print("Brand: ");
	                    String brand = sc.nextLine();
	                    System.out.print("Model: ");
	                    String model = sc.nextLine();
	                    System.out.print("Rent per day: ");
	                    double rent = sc.nextDouble();

	                    carService.addCar(new Car(cid, brand, model, rent));
	                    System.out.println("Car added.");
	                    break;

	                case 2:
	                    System.out.println("Available Cars:");
	                    for (Car c : carService.listAvailableCars()) {
	                        System.out.println(c);
	                    }
	                    break;

	                case 3:
	                    System.out.print("Customer ID: ");
	                    String uid = sc.nextLine();
	                    System.out.print("Name: ");
	                    String name = sc.nextLine();
	                    System.out.print("Phone: ");
	                    String phone = sc.nextLine();
	                    customerService.addCustomer(new Customer(uid, name, phone));
	                    System.out.println("Customer added.");
	                    break;

	                case 4:
	                    System.out.print("Car ID: ");
	                    String rcid = sc.nextLine();
	                    System.out.print("Customer ID: ");
	                    String cuid = sc.nextLine();
	                    System.out.print("Start Date (YYYY-MM-DD): ");
	                    LocalDate sdate = LocalDate.parse(sc.nextLine());
	                    System.out.print("End Date (YYYY-MM-DD): ");
	                    LocalDate edate = LocalDate.parse(sc.nextLine());

	                    System.out.println(rentalService.rentCar(rcid, cuid, sdate, edate));
	                    break;

	                case 5:
	                    System.out.print("Record ID: ");
	                    String rid = sc.nextLine();
	                    System.out.println(rentalService.returnCar(rid));
	                    break;

	                case 6:
	                    for (var r : rentalService.getAllRecords()) {
	                        System.out.println(r);
	                    }
	                    break;

	                case 7:
	                    System.out.println("Exiting...");
	                    System.exit(0);
	            }
	        }

	}

}
