package com.javaintroduction;

public class cricketer {
	
	//Declaration
	//static variables
	static int CountryID;
	static String countryname;
	//instance variable
	int jerseyno;
	String crictekerName;

	public static void main(String[] args) {
     
		System.out.println("welcome to india cricketer team!");
		CountryID=91;//variable
		countryname="india";
		//Accessing
		System.out.println(CountryID);
		System.out.println(countryname);
		
		cricketer msd =new cricketer();//object creation
		
		System.out.println(msd.jerseyno);
		
		System.out.println(msd.crictekerName);
		
	}

}
