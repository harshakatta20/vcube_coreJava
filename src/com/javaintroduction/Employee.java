package com.javaintroduction;

public class Employee {
	{
	System.out.println("instance block called!");
	}
	//static
	static {
	System.out.println("static block-1called");
}

	public static void main(String[] args) {
     System.out.println("wlecome to java word!");
  
     Employee t= new Employee();
     
     System.out.println("wlecome to vcude");
	}
}