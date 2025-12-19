package com.velocity.interface1.before.java8;

public interface Example1 {

	void add();
	
	/*
	 * If we add another method after saving first one
	 * then compiler gives you an error showing
	 * you have to compulsory implement second method
	 * because before java 8 we don't have default and 
	 * static method. 
	 */
	//void remove();
	
}
