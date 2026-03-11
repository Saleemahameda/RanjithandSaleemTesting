package com.hierarchical;

public class Kid_2_Hierarchy extends Parent_Hierarchy {

    public void bikeManYear() {
        System.out.println(2023);
    }

    public static void main(String[] args) {

        Kid_2_Hierarchy k2 = new Kid_2_Hierarchy();
        k2.bikeColour();
        k2.bikeManYear();
    }
}
