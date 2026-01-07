import java.util.*;

class Demo{
	
	public static void main(String[] args){
	
		int nums[]={0,1,0,3,12};
		int size=nums.length;

        List<Integer> al=new ArrayList<Integer>();

        for(int i=0;i<nums.length;i++){

            if(nums[i]!=0){
                al.add(nums[i]);
            }
        }


	System.out.println("al :"+al);

        nums=new int[size];

        int i=0;
        Iterator cursor=al.iterator();

        while(cursor.hasNext()){
            nums[i]=(int)cursor.next();
            i++;
        }
	
	System.out.println("final array");
	for(int j=0;j<nums.length;j++){
			
		System.out.print(nums[j] +" ");
	}

	System.out.println();

	}
}
