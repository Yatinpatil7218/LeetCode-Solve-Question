

import java.util.*;
class Demo{
	
	public static void main(String[] args){
	
		String s="LVIII";
		 Map<Character,Integer > map=new HashMap<Character ,Integer>();

      map.put('I',1);
      map.put('V',5);
      map.put('X',10);
      map.put('L',50);
      map.put('c',100);
      map.put('D',500);
      map.put('M',1000);

      int sum=0;

      int size=s.length();

      for(int i=0;i<size;i++){

            int data=map.get(s.charAt(i));

            if(i <size-1 && data < map.get(s.charAt(i+1))){
                sum=sum-data;
            }
            else{
                sum=sum+data;
            }

      }

      System.out.println("The sum is:"+sum);
	}
}
