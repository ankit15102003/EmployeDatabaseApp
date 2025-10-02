package com.employee;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

import com.employee.connection.DataBaseConnection;
import com.employee.entiti.EmployeEntit;

public class EmpDao  {
	EmployeEntit emp=new EmployeEntit();
	Scanner scanner=new Scanner(System.in);

Connection conn=DataBaseConnection.getConnection();
DataBaseConnection dataBaseConnection=new DataBaseConnection();
	public void addEmployee(int id,String name,String work,String Address,Double Salary) throws SQLException {
        String sql = "INSERT INTO employe (EmpID,EmpName,EmpWorkType,EmpAddress,EmpSalary )VALUES (?, ?, ?,?,?)";
		
         Connection connection=DataBaseConnection.getConnection();
		PreparedStatement ps=connection.prepareStatement(sql);
		ps.setInt(1, emp.setEmployID(id));
		ps.setString(2, emp.setEmployeName(name));
		ps.setString(3, emp.setEmpWork(work));
		ps.setString(4,emp.setAddress(Address));
		ps.setDouble(5, emp.setSalary(Salary));
	int i=	ps.executeUpdate();
	if (i>0) {
		System.out.println("data sucessfully insert");
		
	}
	else {
		System.out.println("Something server Error");
	}
    }

	public void ShowAll() throws SQLException {
		String sql="select * from employe";
		 Connection connection=DataBaseConnection.getConnection();
		Statement st=connection.createStatement();
ResultSet rs=st.executeQuery(sql);
while(rs.next()) {
	System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getString(4)+" "+rs.getDouble(5));
	
}
		
		
	}
	public void UpdateEmp(int ids) throws SQLException {
		 System.out.println("enter the id ");
		   ids=scanner.nextInt();
		  System.out.println("enter the Employe Name ");
		  String name=scanner.next();
		  System.out.println("enter the Employe Work");
		  String work=scanner.next();
		  System.out.println("enter the Employe Address");
		  String add=scanner.next();
	System.out.println("enter the Employe Salary");
	double slary=scanner.nextDouble();
	String sql="update employe set EmpName=?,EmpWorkType=?,EmpAddress=?,EmpSalary=? where EmpID=?";
	
	  Connection connection=DataBaseConnection.getConnection();
	PreparedStatement ps=connection.prepareStatement(sql);
			ps.setString(1, name);
			ps.setString(2, work);
			ps.setString(3, add);
			ps.setDouble(4, slary);
			ps.setInt(5, ids);
		int i=ps.executeUpdate();
		if (i>0) {
			System.out.println("Employe update Sucessfully ");

		}else {
			System.out.println("Something server Error");
		}
		
		
	
	}
	public void DeleteEmp(int id) throws SQLException {
		String sql="delete from employe where EmpID=?";
		 Connection connection=DataBaseConnection.getConnection();
			PreparedStatement ps=connection.prepareStatement(sql);
			ps.setInt(1, id);
		int i=ps.executeUpdate();
		if (i>0) {
			System.out.println("Sucessfully Employe Deleted!");
			
		}
		else {
			System.out.println("Something server Error");
		}
		
	}
	

}
