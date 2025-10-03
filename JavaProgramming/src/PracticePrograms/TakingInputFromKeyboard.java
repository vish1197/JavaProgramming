package PracticePrograms;

import java.util.Scanner;

public class TakingInputFromKeyboard {
	
	public static void main(String[] args) {
		//int num=20;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number");
		int num=sc.nextInt();
		System.out.println("Given number is"+num);
	}
	

}
