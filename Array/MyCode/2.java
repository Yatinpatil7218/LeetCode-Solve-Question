

import java.util.*;
class Demo{


	public static void main(String[] args){
		
		Set<Integer> set=new HashSet<Integer>();
		int arr[]={5,4,3,2,2,3,1};
		Arrays.sort(arr);

		for(int i=0;i<arr.length;i++){
			
			System.out.print(arr[i] +" ");
		}
		System.out.println();


		for(int i=1;i<arr.length;i++){
			
			if(arr[i]==arr[i-1]){
				
				set.add(arr[i]);
			}
		}


		System.out.println("To print the Duplicate element");

		System.out.println("Elements are: "+set);
	}
}
