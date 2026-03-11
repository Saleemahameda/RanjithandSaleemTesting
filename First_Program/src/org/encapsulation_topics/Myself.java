package org.encapsulation_topics;

public class Myself {

    private String emailId = "shajahan07898@gmail.com";
    private String password = "Sh123$%78";

    private void profileDetails() {

        System.out.println("Name");
        System.out.println("Number");
        System.out.println("Gender");
        System.out.println("DOB");
    }

    public static void main(String[] args) {

        Myself m = new Myself();
        System.out.println(m.emailId);
        System.out.println(m.password);
        m.profileDetails();
    }
}
