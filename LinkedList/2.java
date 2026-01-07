
import java.math.*;

class Demo{
	
	public static void main(String[] args){
		
		String str="121";

		StringBuffer sb=new StringBuffer();

		for(int i=0;i<str.length();i++){
			
			sb.append(str.charAt(i));
		}

		int num=Integer.parseInt(sb.toString());

		System.out.println("num is :"+num);
	}
}
