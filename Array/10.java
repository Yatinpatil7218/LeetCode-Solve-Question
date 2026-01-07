
import java.util.*;
class Solution {
    public int removeDuplicates(int[] nums) {


            Set set=new HashSet();

            for(int i=0;i<nums.length;i++){

                set.add(nums[i]);
              }

            int Size=set.size();

            Iterator cursor=set.iterator();

            nums=new int[Size];

            int j=0;

            while(cursor.hasNext()){
                nums[j]=(int)cursor.next();
                j++;
            }


	    for(int i=0;i<nums.length;i++){
	    	
		    System.out.print(nums[i] +" ");
	    }
	    System.out.println();

            return Size;

    }

    public static void main(String[] args){

        int arr[]={1,1,2};
        Solution obj=new Solution();
        int k=obj.removeDuplicates(arr);

        System.out.println(k);
    }
}
