package com.day2project1.models;
import com.day2project1.interfaces.Taxable;
public class PartTimeEmployee extends Employee implements Taxable {
   private double hoursWorked;
    private double hourlyRate;
    public PartTimeEmployee(String name, double hoursWorked, double hourlyRate) {
        super(name);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }
    @Override
    public double calculateSalary() {
        return hoursWorked * hourlyRate;
    }
    @Override
    public double calculateTax() {
        return calculateSalary() * 0.05;
    }
}
