package com.velocity.interface1.after.java8;

public interface Example1 {

	void add();
	
	default void display1() {
		System.out.println("This is default from parent");
	}
	
	static void display2() {
		System.out.println("This is Static");
	}
}
