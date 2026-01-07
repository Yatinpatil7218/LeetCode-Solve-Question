
import java.util.*;
class Demo{
	

	public static void main(String[] args){
		
		Set<Integer> set=new HashSet<Integer>();
		ArrayList<Integer> al=new ArrayList<Integer>();
		int max=Integer.MIN_VALUE;
		int nums[]={4,3,2,7,8,2,3,1};
	
		//find the max number

		for(int i=0;i<nums.length;i++){
			
			if(nums[i]>max){
				
				max=nums[i];
			}
		}

		System.out.println("The max number is :"+max);

		//put the array element into the hashset

		for(int i=0;i<nums.length;i++){
			
			set.add(nums[i]);
		}

		System.out.println("The set element is :"+set);

			
		for(int i=1;i<=max;i++){
		
			if(set.contains(i)){
				
			}
			else{
				
				al.add(i);
			}
		}

		System.out.println("The list is :"+al);
	}
}
