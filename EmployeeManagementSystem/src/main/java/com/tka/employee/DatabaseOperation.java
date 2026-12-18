package com.tka.employee;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class DatabaseOperation {
	private static String driverClass="com.mysql.cj.jdbc.Driver";
	private static String databaseUrl="jdbc:mysql://localhost:3306/";
	private static String databaseName="employee_db";
	private static String databaseUsername="root";
	private static String databasePassword="your_database_password";
	private static Connection connection=null;
	private static Statement statement=null;
	private static ResultSet resultSet=null;
	private static PreparedStatement preparedStatement=null;
	Scanner sc = new Scanner(System.in);
	
	public DatabaseOperation() {
		
	}
	
	//open connection
	private void openConnection() {
		try {
			Class.forName(driverClass);
			connection=
					DriverManager.getConnection(databaseUrl+databaseName,databaseUsername,databasePassword);		
		} catch(ClassNotFoundException e) {
			System.out.println(e);
		} catch(SQLException e) {
			System.out.println(e);
		}
	}	
	
	//close connection
	private void closeConnection() {
		try {
			if(statement!=null)
				statement.close();
			if(connection!=null)
				connection.close();
			if(resultSet!=null)
				resultSet.close();
		} catch(SQLException e) {
			System.out.println(e);
		} catch(NullPointerException e) {
			System.out.println(e);
		}
	}
	
	//insert data 
	public void insertEmployee(Employee employee) {
		String query="insert into employee values(?,?,?,?,?,?)";
		try {
			openConnection();
			preparedStatement=connection.prepareStatement(query);
			preparedStatement.setInt(1, employee.getEmployeeId());
			preparedStatement.setString(2, employee.getName());
			preparedStatement.setInt(3, employee.getAge());
			preparedStatement.setString(4, employee.getAddress());
			preparedStatement.setString(5, employee.getDepartment());
			preparedStatement.setDouble(6, employee.getSalary());
			int row=preparedStatement.executeUpdate();
			if(row>0) {
				System.out.println("Employee Data Inserted");
			}
			else {
				System.out.println("Employee Data is not Inserted");
			}
		} catch(SQLException e) {
			System.out.println(e);
		} finally {
			closeConnection();
		}
	}
	
	//delete data
	public void deleteEmployee(Employee employee) {
		String query="delete from employee where employee_id=?";
		try {
			openConnection();
			System.out.println("Enter Employee ID to Delete Data: ");
			int id=sc.nextInt();
			preparedStatement=connection.prepareStatement(query);
			preparedStatement.setInt(1, id);
			int row=preparedStatement.executeUpdate();
			if(row>0) {
				System.out.println("Employee Data Deleted");
			}
			else {
				System.out.println("Employee Data is not Deleted");
			}
		} catch(SQLException e) {
			System.out.println(e);
		} finally {
			closeConnection();
		}
	}
	
	//update data
	public void updateEmployee(Employee employee) {
		String query="update employee set salary=? where employee_id=?";
		try {
			openConnection();
			System.out.println("Enter Employee ID: ");
			int id=sc.nextInt();
			System.out.println("Enter new Employee Salary: ");
			employee.setSalary(sc.nextDouble());
			preparedStatement=connection.prepareStatement(query);
			preparedStatement.setDouble(1, employee.getSalary());
			preparedStatement.setInt(2, id);
			int row=preparedStatement.executeUpdate();
			if (row > 0) {
	            System.out.println("Employee Data Updated");
	        } else {
	            System.out.println("Employee Data Not Updated");
	        }
		} catch(SQLException e) {
			System.out.println(e);
		} finally {
			closeConnection();
		}
	}
	
	//read data
	public void readEmployee(Employee employee) {
		String query="select * from employee";
		try {
			openConnection();
			preparedStatement=connection.prepareStatement(query);
			resultSet = preparedStatement.executeQuery();
			
	        while (resultSet.next()) {
	            System.out.println("Employee ID: " + resultSet.getInt(1));
	            System.out.println("Employee Name: " + resultSet.getString(2));
	            System.out.println("Employee Age: " + resultSet.getInt(3));
	            System.out.println("Employee Address: " + resultSet.getString(4));
	            System.out.println("Employee Department: " + resultSet.getString(5));
	            System.out.println("Employee Salary: " + resultSet.getDouble(6));
	            System.out.println("--------------------------------");
	        }
		} catch (SQLException e) {
			System.out.println(e);
		} finally {
			closeConnection();
		}
	}
	
	
}
