
import java.math.*;
class Demo{

	public static void main(String[] args){
		
		int arr[]={4,3,2,7,8,2,3,1};
	
	
		for(int i=0;i<arr.length;i++){
			
			System.out.print(arr[i]+" ");

		}
			System.out.println();

		for(int i=0;i<arr.length;i++){
			
			int index=Math.abs(arr[i])-1;
			System.out.print(index +" ");
		}

		System.out.println(Math.abs(-2));
	}

}
