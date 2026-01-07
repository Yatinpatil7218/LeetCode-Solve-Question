

import java.util.*;
class Demo{
	
	public static void main(String[] args){
		

		List<List<Integer>> obj=new ArrayList<List<Integer>>();
		Set set=new HashSet();

		int arr[]={1,2,3,4,5,6,7};

		for(int i=0;i<arr.length;i++){
			
			List<Integer> result=Arrays.asList(1,2,4);

			set.add(result);

		}

		obj.addAll(set);

		System.out.println(obj);
	}
}
