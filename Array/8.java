


import java.util.*;


class Demo{
	
	public static void main(String[] args){
		
		List<List<Integer>> obj=new ArrayList<List<Integer>>();

		int arr[]={10000,10000,10000,100000,10000,10000};

		List re=Arrays.asList(arr);

		obj.addAll(re);

		System.out.println(obj);
	}
}
