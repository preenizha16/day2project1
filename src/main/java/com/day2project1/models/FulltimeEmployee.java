package com.day2project1.models;

import com.day2project1.interfaces.Taxable;

public class FulltimeEmployee extends Employee implements Taxable {
private double Salary;

public FulltimeEmployee(String name, double salary) {
    super(name);
    Salary = salary;
}
@Override
public double calculateSalary() {
    return Salary;
}
@Override
public double calculateTax() {
    return Salary * 0.1;  
}
}
