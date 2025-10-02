package com.employee.entiti;

public class EmployeEntit {
	private int employID;
	private String EmployeName;
	private String EmpWork;
	private String Address;
	private double Salary;
	public int getEmployID() {
		return employID;
	}
	public EmployeEntit() {
		super();
		// TODO Auto-generated constructor stub
	}
	public double getSalary() {
		return Salary;
	}
	public double setSalary(double salary) {
		return Salary = salary;
	}
	public int setEmployID(int employID) {
		return this.employID = employID;
	}
	public String getEmployeName() {
		return EmployeName;
	}
	public String setEmployeName(String employeName) {
		return EmployeName = employeName;
	}
	public String getEmpWork() {
		return EmpWork;
	}
	public String setEmpWork(String empWork) {
		return EmpWork = empWork;
	}
	public String getAddress() {
		return Address;
	}
	public String setAddress(String address) {
		return Address = address;
	}
	public EmployeEntit(int employID, String employeName, String empWork, String address, double salary) {
		this.employID = employID;
		EmployeName = employeName;
		EmpWork = empWork;
		Address = address;
		Salary = salary;
	}
	@Override
	public String toString() {
		return "EmployeEntit [employID=" + employID + ", EmployeName=" + EmployeName + ", EmpWork=" + EmpWork
				+ ", Address=" + Address + ", Salary=" + Salary + "]";
	}
	
	

}
 