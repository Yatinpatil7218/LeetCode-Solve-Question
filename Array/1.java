

class ArrayDemo{
	


	public static void main(String[] args){
		int arr[]={7,2,11,10,1};

		int target=9;
		int Arr[]=new int[2];
		for(int i=0;i<arr.length;i++){
			
			if((arr[i]+arr[i+1]) == target){
				
				Arr[0]=arr[i];
				Arr[1]=arr[i+1];
				break ;
			}
		}


		System.out.println("Print the Final Array");

		for(int i=0;i<Arr.length;i++){
			
			System.out.print(Arr[i] +" ");
		}
		System.out.println();

	}
}
