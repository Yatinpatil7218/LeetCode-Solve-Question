
import java.math.BigInteger;

class Demo{
	
	public static void main(String[] args){
		
		int arr[]={1,2,3,4,5,6,7};


		StringBuffer sb=new StringBuffer();

		for(int i=0;i<arr.length;i++){
		
			sb.append(arr[i]);
		}

		//long num=Long.parseLong(sb.toString());

		//num=num+1;

		//System.out.println("num is :"+num);

		//String str=str.toString(num);

		BigInteger big=new BigInteger(sb.toString());
		big = big.add(BigInteger.ONE);
		System.out.println(big);

		String str=String.valueOf(big);
		arr=new int[str.length()];

		for(int i=0;i<str.length();i++){
			
			arr[i]=str.charAt(i) - '0';
		}

		for(int i=0;i<arr.length;i++){
			
			System.out.print(arr[i] +" " );
		}
			System.out.println();
		

	}
}
