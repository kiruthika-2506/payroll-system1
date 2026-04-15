package com.payroll;

public class PayrollApp {

    public static void main(String[] args) {
        PayrollService service = new PayrollService();

        service.addEmployee("Kiruthika", 50000);
        service.addEmployee("John", 40000);

        service.showEmployees();
    }
}