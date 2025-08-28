/**
 * Assignment 6: Vehicle Management System
 * Name: Linh Le
 * Date: 7/29/25
**/

import java.util.Scanner;


public class Vehicles{
    public static void main(String[] args){
        Scanner console = new Scanner(System.in);
        boolean run = true;


        while(run){
            System.out.println("Choose your action:");
            System.out.println("1. Create a car");
            System.out.println("2. Create a Motorcycle");
            System.out.println("3. Create a Truck");
            System.out.println("4. Quit");


            // Loop to ensure that option input validation (only integer is inputted)
            int selection;
            while (true) {      
                if (console.hasNextInt()) {
                    selection = console.nextInt();
                    console.nextLine();
                    break;
                } else {
                    System.out.println("That's not a valid option. Try again.");
                    console.nextLine();
                }
            }


            switch(selection){
                case 1:
                    System.out.println("Creating a car...");


                    System.out.println("Enter make (brand): ");
                    String carMake = console.nextLine();
                    System.out.println("Enter model: ");
                    String carModel = console.nextLine();
                    System.out.print("Enter year of manufacture: ");
                    int carYear = console.nextInt();
                    console.nextLine();
                   
                    Car myCar = new Car(carMake, carModel, carYear);


                    while (true) {
                        System.out.print("Enter fuel type (Petrol/Diesel/Electric): ");
                        String type = console.nextLine();
                        try {
                            myCar.setFuelType(type);
                            break;
                        } catch (IllegalArgumentException e) {
                            System.out.println(e.getMessage());
                        }
                    }


                   
                    System.out.print("Enter number of doors: ");
                    int doors = console.nextInt();
                    myCar.setNumDoors(doors);
                    console.nextLine();


                    // Display car object details
                    System.out.println("\n--- Newly Created Car Details ---");
                    System.out.println("Make: " + myCar.getMake());
                    System.out.println("Model: " + myCar.getModel());
                    System.out.println("Year: " + myCar.getYear());
                    System.out.println("Number of Doors: " + myCar.getNumDoors());
                    System.out.println("Fuel Type: " + myCar.getFuelType());
                    System.out.println();
                    break;
                case 2:
                    System.out.println("Creating a Motorcycle...");


                    System.out.println("Enter make (brand):");
                    String motorMake = console.nextLine();
                    System.out.println("Enter model: ");
                    String motorModel = console.nextLine();
                    System.out.print("Enter year of manufacture: ");
                    int motorYear = console.nextInt();
                    console.nextLine();


                    Motorcycle myMotorcycle = new Motorcycle(motorMake, motorModel, motorYear);


                    while (true) {
                        System.out.print("Enter motorcycle type (sport, cruiser, or off-road): ");
                        String motorType = console.nextLine();
                        try {
                            myMotorcycle.setMotoType(motorType);
                            break;
                        } catch (IllegalArgumentException e) {
                            System.out.println(e.getMessage());
                        }
                    }


                    System.out.print("Enter number of wheels: ");
                    int wheels = console.nextInt();
                    myMotorcycle.setNumWheels(wheels);
                    console.nextLine();


                    // Display motorcycle details
                    System.out.println("\n--- Newly Created Motorcycle Details ---");
                    System.out.println("Make: " + myMotorcycle.getMake());
                    System.out.println("Model: " + myMotorcycle.getModel());
                    System.out.println("Year: " + myMotorcycle.getYear());
                    System.out.println("Number of Wheels: " + myMotorcycle.getNumWheels());
                    System.out.println("Motorcycle Type: " + myMotorcycle.getMotoType());
                    System.out.println();
                    break;
                case 3:
                    System.out.println("Creating a Truck...");


                    System.out.println("Enter make (brand):");
                    String truckMake = console.nextLine();
                    System.out.println("Enter model: ");
                    String truckModel = console.nextLine();
                    System.out.println("Enter year of manufacture: ");
                    int truckYear = console.nextInt();
                    console.nextLine();


                    Truck myTruck = new Truck(truckMake, truckModel, truckYear);


                    System.out.println("Enter truck cargo capacity (in tons): ");
                    int truckCap = console.nextInt();
                    myTruck.setCargoCap(truckCap);
                    console.nextLine();


                    while (true) {
                        System.out.println("Enter transmission type (manual or automatic): ");
                        String transmission = console.nextLine();
                        try {
                            myTruck.setTransmissionType(transmission);
                            break;
                        } catch (IllegalArgumentException e) {
                            System.out.println(e.getMessage());
                        }
                    }


                    // Display truck details
                    System.out.println("\n--- Newly Created Truck Details ---");
                    System.out.println("Make: " + myTruck.getMake());
                    System.out.println("Model: " + myTruck.getModel());
                    System.out.println("Year: " + myTruck.getYear());
                    System.out.println("Capacity (in tons): " + myTruck.getCargoCap());
                    System.out.println("Transmission Type: " + myTruck.getTransmissionType());
                    System.out.println();
                    break;


                case 4:
                    run = false;
                    System.out.println("See you! Closing program.");
                    break;
                default:
                    System.out.println("Invalid option, please try again!");
            }
        }
       
    }
}


// Interface for all types of Vehicles
interface Vehicle {
    String getMake();
    int getYear();
    String getModel();
}


// Interface for Car
interface CarVehicle{
    void setNumDoors(int doors);
    int getNumDoors();


    void setFuelType(String type);
    String getFuelType();
   
}


// Interface for Motorcycle
interface MotorVehicle{
    void setNumWheels(int wheels);
    int getNumWheels();


    void setMotoType(String motoType);
    String getMotoType();
}


// Interface for Truck
interface TruckVehicle {
    void setCargoCap(int capacity);
    int getCargoCap();


    void setTransmissionType(String type);
    String getTransmissionType();
   
}


// Car class implements the Vehicle and CarVehicle interface
// Represents a Car object with attributes like model, make, year made, number of doors, fuel type
class Car implements Vehicle, CarVehicle{
    private String carModel;
    private String carMake;
    private int yearMade;
    private int numOfDoors;
    private String fuelType;


    // Car constructor
    public Car(String model, String make, int year){
        carModel = model;
        carMake = make;
        yearMade = year;
    }


    // Returns the Car maker/manufacturing brand
    public String getMake(){
        return carMake;
    }
    // Returns Car model
    public String getModel(){
        return carModel;
    }
    // Returns year Car was made
    public int getYear(){
        return yearMade;
    }


    // Returns the Car fuel type
    public String getFuelType(){
        return fuelType;
    }
    // Returns the number of doors
    public int getNumDoors(){
        return numOfDoors;
    }


    // Sets the number of doors
    public void setNumDoors(int doors){
        numOfDoors = doors;
    }


    // Sets the fuel type and ensures valid input
    // Only accepts petrol, diesel, or electric
    public void setFuelType(String fuel) {
        if (fuel.equalsIgnoreCase("petrol") ||
            fuel.equalsIgnoreCase("diesel") ||
            fuel.equalsIgnoreCase("electric")) {
            fuelType = fuel.toLowerCase();
        } else {
            throw new IllegalArgumentException("Invalid! Must be sport, cruiser, or off-road.");
        }
    }


}


// Motorcycle class implements the Vehicle and MotorVehicle interface
// Represents a Motorcycle object with attributes like model, make, year made, number of wheels, and type
class Motorcycle implements Vehicle, MotorVehicle{
    private String motoModel;
    private String motoMake;
    private int yearMade;
    private int numOfWheels;
    private String motoType;


    // Motorcycle constructor
    public Motorcycle(String make, String model, int year) {
        motoMake = make;
        motoModel = model;
        yearMade = year;
    }

    // Returns the Motorcycle maker/manufacturing company
    public String getMake(){
        return motoMake;
    }
    // Returns the Motorcycle model
    public String getModel(){
        return motoModel;
    }
    // Returns the year made
    public int getYear(){
        return yearMade;
    }
   
    // Returns the Motorcycle type
    public String getMotoType(){
        return motoType;
    }
    // Returns the number of wheels
    public int getNumWheels(){
        return numOfWheels;
    }


    // Sets the number of wheels
    public void setNumWheels(int wheels){
        numOfWheels = wheels;
    }


    // Sets the Motorcycle type and ensures input validation
    // Only accepts sport, cruiser, or off-road
    public void setMotoType(String motoType){
        if (motoType.equalsIgnoreCase("sport") ||
            motoType.equalsIgnoreCase("crusier") ||
            motoType.equalsIgnoreCase("off-road")) {
            this.motoType = motoType.toLowerCase();
        } else {
            throw new IllegalArgumentException("Invalid! Must be sport, cruiser, or off-road.");
        }
    }


}


// Truck class implements Vehicle and TruckVehicle interface
// Represents Truck object with attributes like model, make, year made, cargo capacity, transmission type
class Truck implements Vehicle, TruckVehicle{
    private String truckModel;
    private String truckMake;
    private int yearMade;
    private int cargoCapacity;
    private String transmissionType;


    // truck constructor
    public Truck(String make, String model, int year){
        truckMake = make;
        truckModel = model;
        yearMade = year;
    }


    // Returns the Truck model
    public String getModel(){
        return truckModel;
    }
    // Returns the Truck maker/manufacturing company
    public String getMake(){
        return truckMake;
    }
    // Returns year Truck was made
    public int getYear(){
        return yearMade;
    }


    // Returns the Truck cargo capacity
    public int getCargoCap(){
        return cargoCapacity;
    }
    // Returns the Truck transmission type
    public String getTransmissionType(){
        return transmissionType;
    }




    // Sets the Truck cargo capacity  
    public void setCargoCap(int capacity){
        cargoCapacity = capacity;
    }


    // Sets the Truck transmission type and ensures input validation
    // Only accepts manual or automatic
    public void setTransmissionType(String type){
        if (type.equalsIgnoreCase("manual") || type.equalsIgnoreCase("automatic")) {
            transmissionType = type.toLowerCase();
        } else {
            throw new IllegalArgumentException("Invalid! Must be manual or automatic.");
        }
    }




}
