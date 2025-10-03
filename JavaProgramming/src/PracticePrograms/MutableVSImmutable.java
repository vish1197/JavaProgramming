package PracticePrograms;

import java.util.Arrays;

public class MutableVSImmutable {

	public static void main(String[] args) {
		int a[]= {20,10,40,50,30};
		
		System.out.println(Arrays.toString(a));
		Arrays.sort(a);//Mutable
		System.out.println(Arrays.toString(a));
	}

}
