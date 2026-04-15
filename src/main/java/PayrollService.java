package com.payroll;

import java.util.ArrayList;
import java.util.List;

public class PayrollService {

    private List<String> employees = new ArrayList<>();

    public String addEmployee(String name, double salary) {
        employees.add(name + " - " + salary);
        return "Employee Added";
    }

    public void showEmployees() {
        System.out.println("---- Employee List ----");
        for (String e : employees) {
            System.out.println(e);
        }
    }

    public List<String> getEmployees() {
        return employees;
    }
}