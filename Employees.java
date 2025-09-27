package com.Hierarchical;

public class Employees extends Person{
	
	int eid;
	double sal;
	String desg;

	public Employees(String name, int age, String dob,int eid,double sal,String desg) {
		super(name, age, dob);
		this.eid=eid;
		this.sal=sal;
		this.desg=desg;
	}
	
	public void employeeDetails()
	{
		System.out.println("Employee Name : "+name);
		System.out.println("Employee Age : "+age);
		System.out.println("Employee DOB : "+dob);
		System.out.println("Employee Eid : "+eid);
		System.out.println("Employee Salary : "+sal);
		System.out.println("Employee Desgniation : "+desg);
		System.out.println("==============================================");
	}

}
