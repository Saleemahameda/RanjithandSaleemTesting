package org.multilevel;

public class EmployeeDetails_2 extends EmployeeDetails_1 {

    private void employeeAddress() {
        System.out.println("Vadapalani");
    }

    public static void main(String[] args) {

        EmployeeDetails_2 e2 = new EmployeeDetails_2();
        e2.empId();
        e2.employeeAddress();
        e2.empName();
    }
}
