package com.abstraction_topics;

// Abstract class (cannot be instantiated directly)
public abstract class Bike {

    // Concrete (non-abstract) method – has body
    public void bikeName() {
        System.out.println("Pulsar");
    }

    public void bikeColour() {
        System.out.println("Black");
    }

    public void bikeCC() {
        System.out.println(200);
    }

    public void bikeManYear() {
        System.out.println(2023);
    }

    // Abstract methods – NO body, must be overridden by child
    public abstract void bikeManDate();

    public abstract void bikeManPlace();
}

