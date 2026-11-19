//  class VehicleException extends RuntimeException {
//     public VehicleException(String message) {
//         super(message);
//     }
// }
  
//  class Vehicle{
//     private int vechicleNumber;
//     private String brand;
//     private int rentalPrice;

//     public Vehicle(int vechicleNumber, String brand, int rentalPrice) {
//         this.vechicleNumber = vechicleNumber;
//         this.brand = brand;
//         this.rentalPrice = rentalPrice;
//     }

//     public int getVechicleNumber() {
//         return vechicleNumber;
//     }

//     public void setVechicleNumber(int vechicleNumber) {
//         this.vechicleNumber = vechicleNumber;
//     }

//     public String getBrand() {
//         return brand;
//     }

//     public void setBrand(String brand) {
//         this.brand = brand;
//     }

//     public int getRentalPrice() {
//         return rentalPrice;
//     }

//     public void setRentalPrice(int rentalPrice) {
//         this.rentalPrice = rentalPrice;
//     }

//     void display(){
//     System.out.println("vechicleNumber : " + vechicleNumber);
//     System.out.println("brand: " + brand);
//     System.out.println("rentalPrice: " + rentalPrice);
//     }

// }
// // bike

//   class Bike extends Vehicle {
//     private int engineCapacity;
//     private int mileage;

//     public Bike(int vechicleNumber, String brand, int rentalPrice, int engineCapacity, int mileage) {
//         super(vechicleNumber, brand, rentalPrice);
//         this.engineCapacity = engineCapacity;
//         this.mileage = mileage;
//     }

//     @Override
//     public void display() {
//         System.out.println("bike details:");
//         super.display();
//         System.out.println("Engine Capacity: " + engineCapacity);
//         System.out.println("Mileage: " + mileage);
//     }


//     public static void main(String[] args) {
//        Bike b = new Bike(101,"toyato",2400,30,1600);
//        b.display();
//   }
// }
                                                                                                                                                                                      



// // car

//  class Car extends Vehicle{
//     private int seat;
//     private String fuelType;

//     public Car(int vechicleNumber, String brand, int rentalPrice, int seat, String fuelType){
//         super(vechicleNumber,brand,rentalPrice);
//         this.seat =seat;
//         this.fuelType=fuelType;
//     }


//     @Override
//     public void display(){
//         System.out.println("car details: ");
//         super.display();
//         System.out.println("seat : " +seat);
//         System.out.println("fuelType : "+ fuelType); 
//     }


// }

// // main

// public class Main {
//     public static void main(String[] args) {
//         try {
//             // Create an array of Vehicle references containing one Car and one Bike
//             Vehicle[] vehicles = new Vehicle[2];
//             vehicles[0] = new Car(1, "Toyota", 100, 5, "Petrol");
//             vehicles[1] = new Bike(2, "Honda", 200, 100, 1000);

//             // Demonstrate polymorphism by calling display() on each object
//             for (Vehicle vehicle : vehicles) {
//                 vehicle.display();
//             }

//             // Use exception handling to validate that rentalPrice is positive and seats/engineCapacity are positive
//             try {
//                 Car car = new Car(3, "Ford", -50, 3, "Diesel");
//                 car.display();
//             } catch (VehicleException e) {
//                 System.out.println(e.getMessage());
//             }

//             try {
//                 Bike bike = new Bike(4, "Yamaha", -100, 20, 2000);
//                 bike.display();
//             } catch (VehicleException e) {
//                 System.out.println(e.getMessage());
//             }
//         } catch (Exception e) {
//             e.printStackTrace();
//         }
//     }
// }








