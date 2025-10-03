package PracticePrograms;

import java.util.Scanner;

public class TakingMultipleInputsFromKeyboard {
	public static void main(String[] args) {

	Scanner sc=new Scanner(System.in);
	
	/*System.out.println("Enter the first number");
	int num1=sc.nextInt();
	
	System.out.println("Enter the second number");
	int num2=sc.nextInt();
	
	System.out.println("Addtion of 2 numbers:"+(num1+num2));*/
	
	System.out.println("enter the name");
	String name=sc.next();
	System.out.println("your name is:"+name);
	
	System.out.println("Enter your age:");
	int age=sc.nextInt();
	System.out.println("your age is:"+age);
	
	System.out.println("Enter unknown value:");
	Object value=sc.next();
	System.out.println("The unknown value:"+value);
	
	
	
	}
}
