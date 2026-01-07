

class Demo{
	
	public static void main(String[] args){
		
		int arr[]={2,3,1,2,4,3};

		int minSum=Integer.MAX_VALUE;
		int target=7;
		int minLength=Integer.MAX_VALUE;
		int start=-1;
		int end=-1;

		int s=-1;
		int e=-1;

		for(int i=0;i<arr.length;i++){
			
			int sum=0;

			for(int j=i;j<arr.length;j++){
				
				sum=sum+arr[j];

				if(sum==target){
					
					//minSum=sum;
					start=i;
					end=j;

					if((end-start)<minLength){
						minLength=end-start;

						s=start;
						e=end;			
					}
				}
			}
		}

		//System.out.println("Minsum is :"+minSum);

		System.out.println("That subArray have minsum ");

		System.out.println("Start is :"+s);
		System.out.println("end is :"+e);
		for(int i=s;i<=e;i++){
			
			System.out.print(arr[i] +" ");
		}

		System.out.println();

	}
}
