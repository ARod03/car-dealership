package com.pluralsight;


import java.util.Scanner;

public class UserInterface {
    Scanner scanner = new Scanner(System.in);
    public void display() {
        Dealership dealership = DealershipFileManager.getDealership();

        while(true){
            System.out.println("Welcome to our Dealership menu! What would you like to do?");
            System.out.println("1. List all vehicles");
            System.out.println("2. Search by price range");
            System.out.println("3. Search by make/model");
            System.out.println("4. Search by year range");
            System.out.println("5. Search by color");
            System.out.println("6. Search by mileage range");
            System.out.println("7. Search by vehicle type");
            System.out.println("8. Add a vehicle");
            System.out.println("9. Remove a vehicle");
            System.out.println("10. Exit");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    listAllVehicles(dealership);
                    break;
                case "2":
                    searchByPrice(dealership);
                    break;
                case "3":
                    searchByMakeModel(dealership);
                    break;
                case "4":
                    searchByYear(dealership);
                    break;
                case "5":
                    searchByColor(dealership);
                    break;
                case "6":
                    searchByMileage(dealership);
                    break;
                case "7":
                    searchByType(dealership);
                    break;
                case "8":
                    addVehicle(dealership);
                    break;
                case "9":
                    removeVehicle(dealership);
                    break;
                case "0":
                    System.out.println("Thank you for using our dealership! Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }


}
