package com.polymorphism_topics;

public class EmployeeDetails {

    // No-arg method
    public void employee() {
        System.out.println("***Employee Details***");
    }

    // Overload 1: single String
    public void employee(String name) {
        System.out.println("Employee Name: " + name);
    }

    // Overload 2: int + long (different types & order)
    public void employee(int id, long mobile) {
        System.out.println("Employee ID: " + id);
        System.out.println("Employee Mob Number: " + mobile);
    }

    // Overload 3: two chars (same type, but different count)
    public void employee(char initial, char gender) {
        System.out.println("Employee Initial: " + initial);
        System.out.println("Employee Gender: " + gender);
    }

    public static void main(String[] args) {
        EmployeeDetails ed = new EmployeeDetails();

        ed.employee();                        // ***
        ed.employee("Santhosh");              // name
        ed.employee(74521, 8667574819L);      // id + mobile (note: L for long)
        ed.employee('A', 'M');                // initial + gender

        // You can mix them
        System.out.println("-------------------");
        ed.employee();                        // header
        ed.employee("Santhosh");
        ed.employee(74521, 8667574819L);
        ed.employee('A', 'M');
    }
}