package com.hierarchical;

public class Kid_1_Hierarchy extends Parent_Hierarchy {

    public void bikeCC() {
        System.out.println(200);
    }

    public static void main(String[] args) {

        Kid_1_Hierarchy k1 = new Kid_1_Hierarchy();
        k1.bikeCC();
        k1.bikeColour();
    }
}
