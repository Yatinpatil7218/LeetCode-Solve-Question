



class Demo{
	
	public static void main(String[] args){
		
		int N=10;
	
		int count=0;
		for(int i=1;i<N;i++){
			
			if(i%1==0 && i%i==0 && i%2!=0 ){
				
				System.out.println("The Prime number is :"+i);
				count++;
			}
		}

		System.out.println("The prime number count is :"+count);
	}
}
