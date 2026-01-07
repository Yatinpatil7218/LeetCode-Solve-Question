
import java.util.*;
class Demo{

	
	public static void main(String[] args){
		
		List<List<Integer>> obj=new ArrayList<List<Integer>>();
		Set set=new HashSet();
		Lisclass Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {


        List<List<Integer>> obj=new ArrayList<List<Integer>>();

        Set<List<Integer>> set=new HashSet<List<Integer>>();

        Arrays.sort(nums);

        for(int i=0;i<nums.length;i++){

            for(int j=i+1;j<nums.length;j++){

                    int start=j+1;
                    int end=nums.length-1;

                while(start<end){

                    int sum=nums[i]+nums[j]+nums[start]+nums[end];

                    if(sum==target){

                         

                            List<Integer> result=Arrays.asList(nums[i],nums[j],nums[start],nums[end]);
                            Collections.sort(result);

                            set.add(result);
                            start++;
                            end--;
                       
                    }

                    else if(sum <target){
                        start++;
                    }
                    else {
                        end--;
                    }
                }

              
            }

           

        }

         obj.addAll(set);

            return obj;

    }


        
    

    public static void main(String[] args){

        int arr[]={1,0,-1,0-2,2};
        
        Solution obj=new Solution();

        List<List<Integer>> result=obj.fourSum(arr,0);


        System.out.println("Print the Final List");

        System.out.println(result);
        
    }
} ll=Arrays.asList();

		set.add(ll);

		obj.addAll(set);

		System.out.println(obj);

	}
}
