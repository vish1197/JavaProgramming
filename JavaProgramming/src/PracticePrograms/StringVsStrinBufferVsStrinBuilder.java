package PracticePrograms;

public class StringVsStrinBufferVsStrinBuilder {

	public static void main(String[] args) {
		//String -Immutable
		/*String s="welcome";
		s.concat("to Java");
		System.out.println(s);//Immutable, cannot change original value's*/
		
		//StrinBuffer-mutable
		/*StringBuffer s=new StringBuffer("welcome");
		s.append("to java");
		System.out.println(s); //Mutable ,we can change original value*/
		
		
		//StringBuilder-mutable"
		StringBuilder s=new StringBuilder("welcome");
		s.append("to java");
		System.out.println(s);

	}

}
