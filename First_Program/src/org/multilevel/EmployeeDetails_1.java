package org.multilevel;

public class EmployeeDetails_1 extends EmployeeDetails {

    protected void employeeNumber() {
        System.out.println(86675748191L);
    }

    public static void main(String[] args) {

        EmployeeDetails_1 e1 = new EmployeeDetails_1();
        e1.empId();
        e1.employeeNumber();
    }
}
