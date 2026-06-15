package com.esp.employee_management_system.controller;

import java.util.*;

import com.esp.employee_management_system.dao.EmployeeDao;
import com.esp.employee_management_system.entity.Employee;

public class EmployeeController {
	public static void main(String[] args) {
		System.out.println("WELCOME-TO-EMPLOYEE-MANAGEMENT-SYSTEM");
		System.out.println("-------------------------------------");
		   
		Scanner sc=new Scanner(System.in);
		System.out.println("Please Enter EmpId:");
		int empid=sc.nextInt();
		System.out.println("Please Enter Name:");
		String name=sc.next();
		System.out.println("Please Enter Email:");
		String email=sc.next();
		System.out.println("Please Enter Salary:");
		double salary=sc.nextDouble();
		System.out.println("Please Enter Phno:");
		long phone=sc.nextLong();
		System.out.println("Please Enter Gender:");
		String  gender=sc.next();
		System.out.println("Please Enter Address:");
		String address=sc.next();
		System.out.println("Please Enter Dept:");
		String dept=sc.next();
		
		System.out.println(name + dept);
		
		//Bind the user data into object form
		
		
		Employee emp=new Employee();
		emp.setEmpid(empid);
		emp.setAddress(address);
		emp.setName(name);
		emp.setDepartment(dept);
		emp.setEmail(email);
		emp.setGender(gender);
		emp.setSalary(salary);
		emp.setPhone(phone);
		
		EmployeeDao dao=new EmployeeDao();
		boolean b=dao.saveEmployee(emp);
		
		if(b)
			System.out.println("Employee details inserted Succesfully...");
		else
			System.out.println("Something went Wrong...");
	}

}
