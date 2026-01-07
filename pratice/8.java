

import java.math.BigInteger;
class Demo{

	public static void main(String[] args){
		
		String str1="11";
		String str2="1";

		BigInteger b1=new BigInteger(str1,2);
		System.out.println(b1);
		BigInteger b2=new BigInteger(str2,2);

		BigInteger b3=b1.add(b2);

		String str=b3.toString(2);
		System.out.println("The final binary string is :"+str);
		

		str=str+'c';
		System.out.println("The final binary string is :"+str);

	}
}
