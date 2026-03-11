package com.typecasting_concepts;

public class Bike extends Bus {

    public void bikeName() {
        System.out.println("Pulsar");
    }

    public void bikeColour() {
        System.out.println("Black");
    }

    public static void main(String[] args) {

        Bus b = new Bike(); // Upcasting

        b.busName();
        b.busColour();

        Bike c = (Bike) new Bus();  // DownCasting
        c.bikeColour();
        c.busColour();
    }
}