import java.util.*;

class Demo{


	public static void main(String[] args){
		
		int arr[]={3,2,2,3};
		int val=3;
		 ArrayList<Integer> al=new ArrayList<Integer>();

       for(int i=0;i<arr.length;i++){

            if(arr[i]!=val){
                al.add(arr[i]);
            }

       }

       System.out.println("Array list is :"+al);

       int size=al.size();

       System.out.println("size :"+size);

        int num[]=new int[al.size()];

        Iterator cursor=al.iterator();
        int i=0;
        while(cursor.hasNext()){

            num[i]=(int)cursor.next();
            i++;

        }

	for(int j=0;j<num.length;j++){
		
		System.out.print(num[j] +" ");
	}

	System.out.println();

	}
}
