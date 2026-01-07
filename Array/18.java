

class Demo{
	
	public static void main(String[] args){
		
		int arr[]={2,3,1,2,4,3};

		int minSum=Integer.MAX_VALUE;

		int sum=0;
		int x=-1;
		int start=-1;
		int end=-1;
		
		for(int i=0;i<arr.length;i++){
			

			if(sum==0){
				
				x=i;

			}

			sum=sum+arr[i];

				
			if(sum<minSum){
			
				minSum=sum;
				start=x;
				end=i;
				
			}

			if(sum>0){
				
				sum=0;
			}
		}

		System.out.println("The minSum is :"+minSum);

		for(int i=start;i<=end;i++){
			
			System.out.print(arr[i] +" ");
		}

		System.out.println();
	}
}
