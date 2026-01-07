
import java.util.*;

class Demo{
	

	public static void main(String[] args){
		
		int nums[]={1,2,3,1,2,3};
		int k=2;



		Map<Integer,Integer> map=new HashMap<Integer,Integer>();

        for(int i=0;i<nums.length;i++){

            map.put(nums[i],i);
        }

	System.out.println(map);

	}
}
