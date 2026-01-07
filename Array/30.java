

class Demo{
	
	public static void main(String[] args){
		

		int arr[]={1,2,3,4};

		int answer[]=new int[arr.length];


		for(int i=0;i<arr.length;i++){
			
			int product=1;

			for(int j=0;j<arr.length;j++){
			
				
				if(i==j){
					
					continue;
				}
				else{
					
					product=product*arr[j];
					//System.out.print(product +" ");
				}
			}

			answer[i]=product;
		}


		System.out.println("Print the final Array");

		for(int i=0;i<arr.length;i++){
			
			System.out.print(answer[i] +" ");
		}

		System.out.println();
	}
}


