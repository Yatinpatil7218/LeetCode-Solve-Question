

class Demo{
	
	public static void main(String[] args){
	
		
		int arr[]={5,4,-1,7,8};

		int prefix[]=new int[arr.length];

		prefix[0]=arr[0];

		for(int i=1;i<arr.length;i++){
			
			prefix[i]=prefix[i-1]+arr[i];
		}

		System.out.println("Print the Prefix array");

		for(int i=0;i<prefix.length;i++){
			
			System.out.print(prefix[i] +" ");
		}

		System.out.println();
		int maxSum=Integer.MIN_VALUE;
		for(int i=0;i<prefix.length;i++){
			int sum =0;
			for(int j=i;j<prefix.length;j++){
				
				if(i==0){
					
					sum=prefix[j];
				}
				else{
					
					sum=prefix[j]-prefix[i-1];
				}


				if(sum>maxSum){
					
					maxSum=sum;
				}


			}
		}

		System.out.println("MaxSum is :"+maxSum);
	}
}
