
import java.util.*;
class ArrayDemo{
	
	public static void main(String[] args){
		
		ArrayList<List<Integer>> obj=new ArrayList<List<Integer>>();

		int arr[]={-1,0,1,2,-1,-4};


		for(int i=0;i<arr.length;i++){
		
			for(int j=i+1;j<arr.length;j++){
			
				for(int k=j+1;k<arr.length;k++){
					
					if(i!=j && i!=k && j!=k){
						
						if((arr[i]+arr[j]+arr[k]) == 0){
							
							ArrayList newobj=new ArrayList();

							newobj.add(arr[i]);
							newobj.add(arr[j]);
							newobj.add(arr[k]);

							obj.addAll(newobj);
						}
					}
				}
			}
		}


		System.out.println("Print the list");

		System.out.println(obj);
	}
}
