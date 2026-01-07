


class Demo{
	
	public static void main(String[] args){
	int num=870;
	int rev=870;
	while(num>0){
		
		int rem=num%10;

		System.out.println("Digit are :"+rem);
		num=num/10;
	}

	System.out.println("................."+rev%10);
	}
}
