package com.Hierarchical;

public class Trainer extends Person{
	
	int tid;
	String sub;
	double sal;

	public Trainer(String name, int age, String dob,int tid,String sub,double sal) {
		super(name, age, dob);
		this.tid=tid;
		this.sub=sub;
		this.sal=sal;
	}

}
