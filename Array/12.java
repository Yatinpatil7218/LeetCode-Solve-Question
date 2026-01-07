
import java.util.*;
class Solution {
    public int removeDuplicates(int[] nums) {

                Set<Integer> set =new HashSet<Integer>();

                for(int i=0;i<nums.length;i++){

                    set.add(nums[i]);
                }

                int k=set.size();

                nums=new int[k];

                Iterator cursor=set.iterator();
                int j=0;
                while(cursor.hasNext()){
                    nums[j]=(int)cursor.next();
		    j++;
                }

		System.out.println("Print the unique Array");

		for(int i=0;i<nums.length;i++){
			
			System.out.print(nums[i] +" ");
		}
		System.out.println();


                return  k;

    }

    public static void main(String[] args){

        int arr[]={1,1,2};

        Solution obj=new Solution();

        int k=obj.removeDuplicates(arr);

        System.out.println(k);


    }
}
