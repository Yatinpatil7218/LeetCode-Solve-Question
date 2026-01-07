
import java.util.*;


class Demo{

	public static void main(String[] args){
		
		int nums[]={1,3,5,2,2,4,9,7,6,6,8,8};

		Arrays.sort(nums);

		for(int i=0;i<nums.length;i++){
			
			System.out.print(nums[i] +" ");
		}
		System.out.println();

		int length=nums.length-1;
		for(int i=0;i<nums.length/2;i++){
			
			int temp=nums[i];
			nums[i]=nums[length-i];
			nums[length-i]=temp;
			
		}

		System.out.println("The reverse aray is :");
		for(int i=0;i<nums.length;i++){
			
			System.out.print(nums[i] +" ");
		}
		System.out.println();

		


		
			

	}	


}
