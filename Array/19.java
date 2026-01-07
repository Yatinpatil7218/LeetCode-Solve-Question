


class Demo{
	
	public static void main(String[] args){
		
		int arr[]={2,3,1,2,4,3};
		
		int minLength=Integer.MAX_VALUE;
		int target=7;
		int x=-1;
		int sum=0;
		int start=-1;
		int end=-1;
		int Mstart=-1;
		int Mend=-1;

		for(int i=0;i<arr.length;i++){
			

			if(sum==0){
				
				x=i;
			}

			sum=sum+arr[i];

			if(sum==target){
				
				start=x;
				end=i;
				
				System.out.println("Start "+start);
				System.out.println("end "+end);

				if((end-start)<minLength){
					
					minLength=end-start;
					Mstart=start;
					Mend=end;

					System.out.println("MStart :"+Mstart);
					System.out.println("Mend :"+Mend);

				}
			}


			if(sum<0){
				
				sum=0;
			}
		}


		System.out.println("Print the subarray that have minimum length");

		/*for(int i=Mstart;i<=Mend;i++){
			
			System.out.print(arr[i] +" ");
		}*/

		System.out.println("Mstart :"+Mstart);
		System.out.println("Mend :"+Mend);


	}
}
