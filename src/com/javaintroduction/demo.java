package com.javaintroduction;

public class demo {
	class Demo {

	    // Static Methods
	    static void method1() {
	        System.out.println("Static Method 1");
	        method2();  // calling another static method
	    }

	    static void method2() {
	        System.out.println("Static Method 2");
	        Demo obj = new demo();
	        obj.method3();  // calling instance method
	    }

	    // Instance Methods
	    void method3() {
	        System.out.println("Instance Method 1");
	        method4();  // calling another instance method
	    }

	    void method4() {
	        System.out.println("Instance Method 2");
	    }

	    public static void main(String[] args) {
	        method1();  // calling only one method
	    }
	}

	public static void main(String[] args) {

	}

}
