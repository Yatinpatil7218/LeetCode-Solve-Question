
import java.util.*;


class Demo{
	
	public static void main(String[] args){
	
		Scanner sc=new Scanner(System.in);

		System.out.println("Enter the first String");
		String str1=sc.next();
		System.out.println("Enter the second String");
		String str2=sc.next();
		
		int num1=Integer.parseInt(str1);
		int num2=Integer.parseInt(str2);

		int num=num1*num2;

		System.out.println("Product is :"+num);

		
	}
}
