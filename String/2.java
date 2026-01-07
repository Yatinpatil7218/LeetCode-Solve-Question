


//Amstring Number


class Demo{
	
	public static void main(String [] args){
		
		int digit=0;

		int num=153;
		int num2=num;
		int copy=num;

		while(copy>0){
			
			digit++;
			copy=copy/10;
		}

		System.out.println("Digit is :"+digit);
		
		int sum=0;
		
		while(num2>0){
		
			int rem=num2%10;
			int mul=1;
			for(int i=1;i<=digit;i++){
				
				mul=mul*rem;
			}

			sum=sum+mul;

			num2=num2/10;
		}

		System.out.println("Sum is :"+sum);

		if(sum==num){
			
			System.out.println("Given number is Amstrong");
		}
		else{
			
			System.out.println("Given number is Not AmStrong ");
		}

	}
}
