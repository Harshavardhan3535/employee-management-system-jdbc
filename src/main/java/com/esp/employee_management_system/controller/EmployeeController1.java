package com.esp.employee_management_system.controller;

import java.util.*;

import com.esp.employee_management_system.dao.EmployeeDao;
import com.esp.employee_management_system.entity.Employee;

public class EmployeeController1 {
	public static void main(String[] args) {
		
		EmployeeDao dao=new EmployeeDao();

		
		Scanner sc=new Scanner(System.in);
		
		while(true) {
			
			System.out.println("WELCOME-TO-EMPLOYEE-MANAGEMENT-SYSTEM");
			System.out.println("-------------------------------------");
			System.out.println("1.for insert the record");
			System.out.println("2.for update the record");
			System.out.println("3.for delete the record");
			System.out.println("4.for fetch the all employeee record");
			System.out.println("5.for fetch the employee based on empid");
			System.out.println("6.for exit from the apllication");
			
			System.out.println("Please enter your choice:");
			int choice=sc.nextInt();
			
			switch(choice) {
			case 1:{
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
				
				boolean b=dao.saveEmployee(emp);
				
				if(b)
					System.out.println("Employee details inserted Succesfully...");
				else
					System.out.println("Something went Wrong...");
				break;	
			}
			case 2:{
				System.out.println("please enter empid to update");
				int empid=sc.nextInt();
				sc.nextLine();
				
				System.out.println("please enter name to update");
				String name=sc.nextLine();
				
				System.out.println("please enter email to update: ");
				String email=sc.nextLine();
				
				boolean b=dao.updateEmployee(empid, name, email);
				if(b) {
					System.out.println("Data is Updated");
				}else {
					System.out.println("Data is not Found");
				}
				break ;
			}
			case 3:{
				System.out.println("Please enter the empid to delete emplyoee records:");
				int empid=sc.nextInt();
				
				boolean b=dao.deleteEmployee(empid);
				if(b) {
					System.out.println("data is deleted");
				}else {
					System.out.println("Given empid is not found");
				}
				break;
			}
			case 4:{
				List<Employee> emp=dao.ftechAllEmployee();
				for (Employee employee:emp) {
					System.out.println("Empid:"+employee.getEmpid());
					System.out.println("Name:"+employee.getName());
					System.out.println("Email:"+employee.getEmail());
					System.out.println("Gender:"+employee.getGender());
					System.out.println("Salary:"+employee.getSalary());
					System.out.println("Address:"+employee.getAddress());
					System.out.println("Dept:"+employee.getDepartment());
					System.out.println("Phone: "+employee.getPhone());
					System.out.println("----------------------------");
				}
				break;
			}
			case 5:{
				//call a method
				System.out.println("Please enter the empid to fetch the record: ");
				int empid=sc.nextInt();
				Employee employee=dao.ftechAllEmployeeRecordByEmpid(empid);
				
				System.out.println("Empid:"+employee.getEmpid());
				System.out.println("Name:"+employee.getName());
				System.out.println("Email:"+employee.getEmail());
				System.out.println("Gender:"+employee.getGender());
				System.out.println("Salary:"+employee.getSalary());
				System.out.println("Address:"+employee.getAddress());
				System.out.println("Dept:"+employee.getDepartment());
				System.out.println("Phone: "+employee.getPhone());
				System.out.println("----------------------------");
				break;
			}
			
			default :{
				System.err.println("Input is Invalid Try Again...");
				break;
				}
			
			case 6:{
				System.err.println("Application is Closed...");
				System.exit(0);
			}
			}
		}
	}
}
