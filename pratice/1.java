
import java.util.*;
class Demo{
	

	public static void main(String[] args){
		
		ArrayList<Integer> al=new ArrayList<Integer>();
		
		int arr[]={1,2,3,4,5,6};

		for(int i=0;i<arr.length;i++){
			
			al.add(arr[i]);
		}

		System.out.println("Print the ArrayList :"+al);

		Collections.reverseOrder();
		System.out.println("Print the ArrayList :"+al);


	}
}
