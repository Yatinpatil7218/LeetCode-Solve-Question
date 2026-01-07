import java.util.*;

class ArrayDemo{
	
	int[] twosum(int arr[],int target){
		
		int Arr[]=new int[2];


		for(int i=0;i<arr.length;i++){
			
			if((arr[i]+arr[i+1]) == target){
				
				Arr[0]=arr[i];
				Arr[1]=arr[i+1];
				break;
			}
		}

		return Arr;
	}

	public static void main(String[] args){
		
		int arr[]={2,7,11,8,11};
		int target=9;

		ArrayDemo obj=new ArrayDemo();
		//int final=new int[2];		
		int Arr[]=obj.twosum(arr,target);

		System.out.println("Print the final Array");

		for(int i=0;i<Arr.length;i++){
			
			System.out.print(Arr[i] +" ");
		}

		System.out.println();
	}

}
