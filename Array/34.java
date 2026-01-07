


import java.util.*;


class Demo{
	
	public static void main(String[] args){
		
		int nums[]= {1,2,1,3,2,5};

		Map<Integer,Integer>map =new HashMap<Integer,Integer>();

		ArrayList<Integer> al=new ArrayList<Integer>();


		for(int i=0;i<nums.length;i++){
			
			map.put(nums[i],map.getOrDefault(nums[i],0)+1);
		}

		
		for(int i=0;i<nums.length;i++){
			
			if(map.get(nums[i])==1){
				System.out.println("one count :"+nums[i]);
				
				al.add(nums[i]);
			}
		}	

		System.out.println("The final anwer is :"+al);

		System.out.println("The :"+map.get(5));
	}
}
