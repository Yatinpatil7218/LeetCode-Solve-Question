//minimum sum of the subarray
class Demo{
	
		
	public static void main(String[] args){
		
		int arr[]={2,3,1,2,4,3};

		int minSum=Integer.MAX_VALUE;


		for(int i=0;i<arr.length;i++){
			
			int sum=0;
			for(int j=i;j<arr.length;j++){
				

				sum=sum+arr[i];

				if(sum<minSum){
					
					minSum=sum;
				}
			}

		}

		System.out.println("Print the minmum sum of the subarray is :"+minSum);
	}
}
