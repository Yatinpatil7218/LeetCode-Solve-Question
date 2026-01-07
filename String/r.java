
import java.util.*;

class Demo{


	public static void main(String[] args){
		

		Map<Character ,Integer> map=new HashMap<Character,Integer>();

		String str="Leetcode";

		for(int i=0;i<str.length();i++){
			
			char ch=str.charAt(i);
			map.put(ch,map.getOrDefault(ch,0)+1);
		}


		System.out.println(map);

		
	}

}
