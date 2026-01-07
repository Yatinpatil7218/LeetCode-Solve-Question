
import java.util.*;

class Demo{
	
	void  SlidingWindow(int arr[],int K){
		
		int start=0;
		int end=K;

		ArrayList<Integer> al=new ArrayList<Integer>();

		while(end<=arr.length){
			
			int max=Integer.MIN_VALUE;

			for(int i=start;i<end;i++){
				
				if(arr[i]>max){
					
					max=arr[i];
				}
			}
			
			System.out.println("Max Element is :"+max);
			al.add(max);
			start++;
			end++;
		}

		System.out.println("The AL is :"+al);
	}

	public static void main(String[] args){
		
		int arr[]={1,3,-1,-3,5,3,6,7};

		Demo obj=new Demo();

		obj.SlidingWindow(arr,3);
	}
}
