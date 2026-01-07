

import java.util.*;

class Demo{
	
	public static void main(String[] args){
		
		Set<Character> set=new HashSet<Character>();

		String str="bcabc";

			
		for(int i=0;i<str.length();i++){
			
			if(set.contains(str.charAt(i))){
				
				continue;
			}
			else{
				
				set.add(str.charAt(i));
			}
		}

		System.out.println(set);

		Iterator cursor=set.iterator();
	
		String temp="";
		while(cursor.hasNext()){
			temp=temp+(Character)cursor.next();

		}


		System.out.println("The final String is :"+temp);
	}
}
