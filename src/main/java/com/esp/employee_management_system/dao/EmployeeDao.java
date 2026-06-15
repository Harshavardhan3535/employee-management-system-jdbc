package com.esp.employee_management_system.dao;

import java.sql.Connection;
//import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.esp.employee_management_system.entity.Employee;
import com.qsp.employee_management_system.connection.GetConnection;

public class EmployeeDao {
	Connection con=GetConnection.getConnectionObject();
	public boolean saveEmployee(Employee emp)
	{
		//String url="jdbc:postgresql://localhost:5432/emp-db";
		//String user="postgres";
		//String pass="test";
		String insertQuery="insert into employee values(?,?,?,?,?,?,?,?)";
		try {
			//Class.forName("org.postgresql.Driver");
			//Connection con=DriverManager.getConnection(url,user, pass);
			PreparedStatement pstm=con.prepareStatement(insertQuery);
			
			pstm.setInt(1, emp.getEmpid());
			pstm.setString(2, emp.getName());
			pstm.setString(3, emp.getEmail());
			pstm.setDouble(4, emp.getSalary());
			pstm.setString(5, emp.getGender());
			pstm.setString(6, emp.getAddress());
			pstm.setString(7, emp.getDepartment());
			pstm.setLong(8, emp.getPhone());
			
			
			int rows=pstm.executeUpdate();
			return rows>0;
		}//catch(ClassNotFoundException e){
		//	e.printStackTrace();
		//}
		catch(SQLException s) {
			s.printStackTrace();
		}
		return false;
	}
	
	//design a method to update
	public boolean updateEmployee(int empid, String name, String email) {
		String updateQuery="update employee set name=?,email=? where empid=?";
		try {
			PreparedStatement pstm=con.prepareStatement(updateQuery);
			pstm.setString(1, name);
			pstm.setInt(2, empid);
			pstm.setString(3, email);
			
			int rows=pstm.executeUpdate();
			return rows>0;
		}catch(SQLException e) {
			e.printStackTrace();	
		}
		return false;
	}
	
	//Design a method to delete a record based on EMPID
	
	public boolean deleteEmployee(int empid) {
		String deleteQuery="delete from employee where empid=?";
		try {
			PreparedStatement pstm=con.prepareStatement(deleteQuery);
			pstm.setInt(1, empid);
			
			int row=pstm.executeUpdate();
			return row>0;
		}catch(SQLException e) {
			e.printStackTrace();
		}
		return false;
	}
	
	
	//Design a method to fetch all the employee record 
	public List<Employee> ftechAllEmployee() {
		//it will return list of employee
		
		List<Employee>listEmp=new ArrayList<Employee>();
		String selectQuery="select * from employee";
		try {
			PreparedStatement pstm=con.prepareStatement(selectQuery);
			ResultSet res=pstm.executeQuery();
			while(res.next()) {
				//step 1:fetch record
				int empid=res.getInt("empid");
				String name=res.getString("name");
				String email=res.getString("email");
				double salary=res.getDouble("Salary");
				String gender=res.getString("gender");
				String address=res.getString("address");
				String dept=res.getString("dept");
				long phone=res.getLong("phone");
				
				//step-2:bind data into object
				Employee emp=new Employee();
				emp.setEmpid(empid);
				emp.setName(name);
				emp.setEmail(email);
				emp.setSalary(salary);
				emp.setAddress(address);
				emp.setDepartment(dept);
				emp.setPhone(phone);
				
				//step-3:add every object into list
				listEmp.add(emp);
			}
		}catch(SQLException s) {
			s.printStackTrace();
		}
		return listEmp;
	}
	
	//Design a method to fetch a record based on given EMPID
	public Employee ftechAllEmployeeRecordByEmpid(int employeeID) {
		//it will return list of employee
		
		String selectQuery="select * from employee where empid=?";
		try {
			PreparedStatement pstm=con.prepareStatement(selectQuery);
			pstm.setInt(1, employeeID);
			ResultSet res=pstm.executeQuery();
			if(res.next()) {
				//step 1:fetch record
				int empid=res.getInt("empid");
				String name=res.getString("name");
				String email=res.getString("email");
				double salary=res.getDouble("Salary");
				String gender=res.getString("gender");
				String address=res.getString("address");
				String dept=res.getString("dept");
				long phone=res.getLong("phone");
				
				//step-2:bind data into object
				Employee emp=new Employee();
				emp.setEmpid(empid);
				emp.setName(name);
				emp.setEmail(email);
				emp.setSalary(salary);
				emp.setAddress(address);
				emp.setDepartment(dept);
				emp.setPhone(phone);
				
				return emp;
			}
		}catch(SQLException s) {
			s.printStackTrace();
		}
		return null;
	}
}
