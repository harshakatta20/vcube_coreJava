package com.javaintroduction;

public class TestDemo {
	//static block
	
	static {
		System.out.println("welcome to india cricket team");
		
}
	//static variable
    static int countryId=1;
    static String countryName="india";
    
    int jerseyNo=7;
    String cricketName="msd";
    

    
    
    
	public static void main(String[] args) {

		TestDemo T=new TestDemo();
		System.out.println("countryid:"+countryId );
		System.out.println("countryname:"+countryName);
		
		System.out.println("java program");

		
	System.out.println("jerseyNo:"+T.jerseyNo);
	System.out.println("cricketName:"+T.cricketName);
		
	System.out.println("java program is complete ");

		
			
			
	}
}

