
import java.util.*;

class Demo{
	
	public static void main(String[] args){
		
		int nums[]={1,2,4,5,3,7,8,10,9};
		
		System.out.println("The normal array is ");

		for(int i=0;i<nums.length;i++){
			
			System.out.print(nums[i] +" ");
		}

		System.out.println();
		Arrays.sort(nums,-1);

		for(int i=0;i<nums.length;i++){
			
			System.out.print(nums[i] +" ");
		}
		System.out.println();

	}
}
