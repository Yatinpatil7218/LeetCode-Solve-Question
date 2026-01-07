
import java.util.*;
class ArrayDemo{
	
	public static void main(String[] args){
		
		int arr[]={-1,0,1,2,-1,-4};
		
		int i=0;
		int j=i+1;
		int k=j+1;
		ArrayList obj=new ArrayList();
		while(j<arr.length){
			
			if((arr[i]+arr[j]+arr[k]==0)){
				obj.add(arr[i]);
				obj.add(arr[j]);
				obj.add(arr[k]);
				break;
			}
		}


		System.out.println("Print the list");

		System.out.println(obj);
	}
}
