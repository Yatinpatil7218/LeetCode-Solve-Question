import java.util.*;

class Demo{
	
	String  reverseString(String str,int i){
		
		if(i==str.length()){
			
			return "";
		}

		if(str.charAt(i)== ' '){
			
			return reverseString(str,i+1);
		}

		return reverseString(str,i+1)+str.charAt(i);
	}


	public static void main(String[] args){
		
		String str="  the sky is blue ";
		
		Demo obj=new Demo();
		
		String rev=obj.reverseString(str,0);
		System.out.println("The original String is :"+str);
		System.out.println("The reverse String is :"+rev);


	}

}
