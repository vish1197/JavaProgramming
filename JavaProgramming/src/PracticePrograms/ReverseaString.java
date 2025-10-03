package PracticePrograms;

//public class ReverseaString {

	//public static void main(String[] args) {
		
		/*Approach1
		String s="welcome";
		String rev="";
		
		for(int i=s.length()-1;i>=0;i--) {
			rev=rev+s.charAt(i);
			
		}
		
	System.out.println("Reverse string is:"+rev);*/
		
		
		/*String s="welcome";
		String rev="";
		char a[]=s.toCharArray();
		
		for(int i=a.length-1;i>=0;i--) {
			rev=rev+a[i];
		}
		System.out.println("Reverse string is:"+ rev);
		}*/
		
		public class Main
		{
		    public static void main(String[] args) {
		        String s="Vishal";
		        String nstr="";
		        for(int i=s.length()-1;i>=0;i--)
		        {
		            nstr=nstr+s.charAt(i);
		        }
		        System.out.println("reverse string is"+nstr);
		    }
		}
	
