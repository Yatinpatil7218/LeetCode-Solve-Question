

import java.util.*;


class Demo{
	
	int  thirdMax(int arr[]){
		

		Set<Integer> set=new HashSet<Integer>();

		for(int i=0;i<arr.length;i++){
			
			set.add(arr[i]);
		}

		arr=new int[set.size()];

		Iterator cursor=set.iterator();
		int j=0;
		while(cursor.hasNext()){
		
			arr[j]=(int)cursor.next();
			j++;
		}
		
		System.out.println("Print the actual Array");
		for(int i=0;i<arr.length;i++){
			
			System.out.print(arr[i] +" ");
		}
		System.out.println();

		//find 1st max number

		int max1=Integer.MIN_VALUE;

		for(int i=0;i<arr.length;i++){
			
			if(arr[i]>max1){
				
				max1=arr[i];
			}
		}

		System.out.println("The 1St max number is :"+max1);


		//2nd max number

		int max2=Integer.MIN_VALUE;

		for(int i=0;i<arr.length;i++){
			
			if(arr[i]>max2 && arr[i]<max1){
				
				max2=arr[i];
			}
		}

		System.out.println("The 2nd max number is :"+max2);

		//3rd max number

		int max3=Integer.MIN_VALUE;

		for(int i=0;i<arr.length;i++){
			
			if(arr[i]>max3 && arr[i]<max2 && arr[i]<max1){
				
				max3=arr[i];
			}
		}

		System.out.println("The 3rd max number is :"+max3);

		if(max3<0){
			
			return  max1;
		}
		else{
			
			return max3;
		}
	}

	public static void main(String[] args){
		
		int arr[]={3,2,1};

		Demo obj=new Demo();

		int ret=obj.thirdMax(arr);

		System.out.println("The 3rd max number is :"+ret);
	}
}
