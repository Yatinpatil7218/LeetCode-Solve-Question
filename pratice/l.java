

import java.math.BigInteger;

class Demo{
	
		String str1="10";
		String str2="10";
		BigInteger big1=new BigInteger(str1);
		BigInteger big2=new BigInteger(str2);

		BigInteger res=big1.add(BigInteger.ONE);
		String str=res.toString();
		
	public static void main(String[] args){
		
		Demo obj=new Demo();
		System.out.println(obj.str);
	
	}
}
