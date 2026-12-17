package com.tka.employee;

import java.util.Scanner;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Employee extends Person {
	private int employeeId;
    private String department;
    private double salary;
    private static Scanner sc=new Scanner(System.in);
    
    public void acceptEmployee() {
    		System.out.println("Enter Employee ID: ");
		this.setEmployeeId(sc.nextInt());
    		System.out.println("Enter Employee Name: ");
    		this.setName(sc.next());
    		System.out.println("Enter Employee Age: ");
    		this.setAge(sc.nextInt());
    		System.out.println("Enter Emplyee Address: ");
    		this.setAddress(sc.next());
    		System.out.println("Enter Employee Department: ");
    		this.setDepartment(sc.next());
    		System.out.println("Enter Employee Salary: ");
    		this.setSalary(sc.nextDouble());
    	
    }
    
}
