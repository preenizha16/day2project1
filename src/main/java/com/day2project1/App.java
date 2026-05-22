package com.day2project1;
import java.util.ArrayList;
import java.util.List;

import com.day2project1.interfaces.Taxable;
import com.day2project1.models.Employee;
import com.day2project1.models.FulltimeEmployee;
import com.day2project1.models.PartTimeEmployee;

/**
 * Hello world!
 *
 */
public class App {

    public static void main( String[] args )
    {
       List<Taxable>employees=new ArrayList<>();
       employees.add(new FulltimeEmployee("John",3000));
       employees.add(new FulltimeEmployee("Jane",4000));
       employees.add(new FulltimeEmployee("Doe",5000));
      employees.add(new FulltimeEmployee("Smith",6000));
  employees.add(new FulltimeEmployee("Emily",7000));
       //Partime Employee
         employees.add(new PartTimeEmployee("Alice",20,80));
         employees.add(new PartTimeEmployee("Bob",25,60));
    employees.add(new PartTimeEmployee("Charlie",30,40));
    employees.add(new PartTimeEmployee("David",35,20));
    employees.add(new PartTimeEmployee("Eve",40,10));
       for(Taxable emp:employees){
           System.out.println("Employee:"+((Employee)emp).getName());
System.out.println("Tax:"+emp.calculateTax());
System.out.println("------------------------------");
}
    }
}
