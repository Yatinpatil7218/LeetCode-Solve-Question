



import java.math.BigInteger;
class Demo{
	
	public static void main(String[] args){
		
		int arr[]={9,9};

		StringBuffer sb=new StringBuffer("");

		for(int i=0;i<arr.length;i++){
			
			sb.append(arr[i]);
		}

		System.out.println("sb is :"+sb);

		BigInteger big=new BigInteger(sb.toString());

		big=big.add(BigInteger.ONE);

		String str=String.valueOf(big);


		System.out.println("String is :"+str);
		System.out.println("Print the ArrayList :"+al);

		int digit[]=new int[str.length()];

		for(int i=0;i<str.length();i++){
			
			digit[i]=str.charAt(i)-'0';
			System.out.println(digit[i]);
		}
	}
}
