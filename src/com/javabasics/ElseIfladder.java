package com.javabasics;

public class ElseIfladder {

	public static void main(String[] args) {
		
		int age =23;
		
		if(age >=22 & age <= 32) {
			
			System.out.println("Eligible for marriage");
			
		} else if(age < 22){
			
			System.out.println("Have some patience come when u reach 22");
		} else{
			
			System.out.println("u have lot patience try ur best");
		}
 
		int number=60;
		
		if(number >= 22 && number <=32) {
			System.out.println("number is in the range");
		}else if(number <22){
			System.out.println("number is in below the range");
			
		}else {
			System.out.println("number is out of the range");
		}

	}
	
	
}
