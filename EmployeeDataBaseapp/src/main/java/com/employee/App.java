package com.employee;

import java.sql.SQLException;
import java.util.Scanner;


public class App {

	public static void main(String[] args) throws SQLException {
		int i=0,choice = 0;
		 Scanner scanner=new Scanner(System.in);
		
		 EmpDao dao=new EmpDao();
		
		while(true){
			System.out.println("_____EMPLOYEE MENU__________");
			System.out.println("enter 1 to add the new Employe");
			System.out.println("enter 2 show the all employee");
			System.out.println("enter 3 to update the employee deteal");
			System.out.println("enter 4 to delete the employe");
		
		System.out.println("enter the choice");
		choice=scanner.nextInt();
		switch (choice) {
		case 1:
		  System.out.println("enter the id ");
		  int id=scanner.nextInt();
		  System.out.println("enter the Employe Name ");
		  String name=scanner.next();
		  System.out.println("enter the Employe Work");
		  String work=scanner.next();
		  System.out.println("enter the Employe Address");
		  String add=scanner.next();
	System.out.println("enter the Employe Salary");
	double slary=scanner.nextDouble();
	dao.addEmployee(id, name, work, add, slary);
			
			break;
			case 2:
				dao.ShowAll();
				break;
				case 3:
					System.out.println("enter the id which you update");
					int EmpID=scanner.nextInt();
					dao.UpdateEmp(EmpID);
					break;
					case 4:
						System.out.println("enter the id which you delete");
						int Empid=scanner.nextInt();
						dao.DeleteEmp(Empid);
						break;
		default:
			System.out.println("Can't find the particular choice please Enter the valid choice for give choice");
			break;
		}
	}

}}
