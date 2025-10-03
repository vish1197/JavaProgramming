package PracticePrograms;

import java.util.Arrays;

public class Split {
    public static void main(String[] args) {
        String name= "Pramukh Shanataram Bharadwaj";
        String[] parts=name.split(" ");
        /*StringBuilder result=new StringBuilder();
        
        
        for(int i=0;i<parts.length-1;i++){
            result.append(parts[i].charAt(0)).append(".");
        }
        result.append(parts[parts.length-1]);
        
        System.out.println("result-"+result.toString());*/
        System.out.println(Arrays.toString(parts));
        
    }

}
