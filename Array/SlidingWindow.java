



class Demo{
	
	public static void main(String[] args){
		
		int arr[]={1,3,-1,-3,5,3,6,7};


		int start=0;
		int end=3;

		while(end<=arr.length){
		
			int max=Integer.MIN_VALUE;
			
			for(int i=start;i<end;i++){
				
				if(arr[i]>max){
					
					max=arr[i];
				}
			}

			System.out.println("The max element is :"+max);
			start++;
			end++;
		}
	}
}
