



class Demo{
		
	int[] findProduct(int nums[]){
		
	
		int[] answer =new int[nums.length];
		for(int i=0;i<nums.length;i++){
			
			int product=Product(i,nums);

			answer[i]=product;


		}

		return answer;

	}

	int Product(int N,int nums[]){
		
	
		int product=1;

		for(int i=0;i<nums.length;i++){
			
			if(i==N){
				
				continue;
			}
			else{
				
				product=product*nums[i];
			}
		}

		return product;
	}

	
	public static void main(String[] args){
		

		int nums[]={1,2,3,4};

		Demo obj=new Demo();

		int arr[]=obj.findProduct(nums);
		
		System.out.println("Print the final array ");

		for(int i=0;i<arr.length;i++){
			
			System.out.print(arr[i] +" ");
		}

		System.out.println();

	}
}
