
import java.util.*;

class Demo{
	
	public static void main(String[] args){
			
		Map<Integer,Integer> map=new HashMap<Integer,Integer>();
		ArrayList<Integer> al=new ArrayList<Integer>();

		int nums[]={4,3,2,7,8,2,3,1};

		for(int i=0;i<nums.length;i++){
			
			map.put(nums[i],map.getOrDefault(nums[i],0)+1);
		}

		System.out.println("The size of the map is :"+map.size());

		System.out.println(map);

		for(int i=0;i<nums.length;i++){
			
			if(map.get(nums[i])==2){
				
				al.add(nums[i]);
			}
		}

		System.out.println("The list is :"+al);
	}	
}
