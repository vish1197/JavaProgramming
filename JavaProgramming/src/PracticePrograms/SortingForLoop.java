package PracticePrograms;

public class SortingForLoop {

	public static void main(String[] args) {
		int a[]={50,20,40,10,100};
		
		for(int i=0;i<a.length-1;i++) {
			for(int j=0;j<a.length-1-i;j++) {
				
				if(a[j]>a[j+1]) {
					int temp=a[j];
					a[j]=a[j+1];
					a[j+1]=temp;	
				}
				
			}
			
		}
		System.out.println("Sorted array:");
		for(int num:a){
			System.out.println(num +"");
		}
			
		}

}
