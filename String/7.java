



class Demo{
	
	public static void main(String[] args){
		
		String str1="11";
		String str2="1";

		int num1=Integer.parseInt(str1,2);

		System.out.println("Nums is :"+num1);
		int num2=Integer.parseInt(str2,2);

		int num3=num1+num2;

		String binary=Integer.toBinaryString(num3);

		System.out.println("The Binary String is :"+binary);
	}
}
