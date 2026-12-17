package com.tka.employee;

public class MainClass {
	public static void main(String[] args) {
		Employee employee=new Employee();
//		employee.acceptEmployee();
		DatabaseOperation databaseOperation=new DatabaseOperation();
//		databaseOperation.insertEmployee(employee);
		
//		databaseOperation.deleteEmployee(employee);
		
//		databaseOperation.updateEmployee(employee);
		
		databaseOperation.readEmployee(employee);
	}
}
