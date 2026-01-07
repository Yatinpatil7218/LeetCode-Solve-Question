import java.util.*;

class Demo{
	
	String  reverseString(String str,int i){
		
		if(i==str.length()){
			
			return "";
		}

		return reverseString(str,i+1)+str.charAt(i);
	}


	public static void main(String[] args){
		
		Scanner sc=new Scanner(System.in);

		System.out.println("Enter the String");

		String str=sc.next();
		
		Demo obj=new Demo();
		
		String rev=obj.reverseString(str,0);

		System.out.println("The reverse String is :"+rev);


	}

}
