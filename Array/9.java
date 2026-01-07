

import java.util.*;
class Demo{
	
	public static void main(String[] args){
		
		ArrayList obj=new ArrayList();
		Set set =new HashSet();

		int arr[]={1,1,2};

		for(int i=0;i<arr.length;i++){
			
			set.add(arr[i]);
		}



		System.out.println(set);

		System.out.println(set.size());

		System.out.println("Iterator list");
		Iterator cursor=set.iterator();
		arr=new int[set.size()];
		int i=0;
		while(cursor.hasNext()){
			
			//System.out.println(cursor.next());	
			arr[i]=(int)cursor.next();
			i++;
		}

		System.out.println("Print  the actual array");
		//arr=new int[set.size()];
		for(int j=0;j<set.size();j++){
			
			System.out.print(arr[j] +" ");
		}

		System.out.println();

		for(int j=0;j<arr.length;j++){
			
			System.out.print(arr[j] +" ");
		
		
		}
		System.out.println();
	}
}
