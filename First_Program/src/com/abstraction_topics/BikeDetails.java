package com.abstraction_topics;

//Concrete subclass that extends abstract class
public class BikeDetails extends Bike {

 @Override
 public void bikeManDate() {
     System.out.println("24-07-2023");
 }

 @Override
 public void bikeManPlace() {
     System.out.println("Pune");
 }

 public static void main(String[] args) {
     // We cannot do: Bike b = new Bike();  → compile error (abstract)

     BikeDetails bd = new BikeDetails();   // Upcasting (good practice)
     // or directly: BikeDetails bd = new BikeDetails();

     bd.bikeName();       // Pulsar
     bd.bikeCC();         // 200
     bd.bikeManPlace();   // Pune
     bd.bikeManDate();    // 24-07-2023
 }
}