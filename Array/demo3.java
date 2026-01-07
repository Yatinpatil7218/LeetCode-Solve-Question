

class Demo{


	public static void main(String[] arbs){
		int arr[]={7,2,8,5,0,9,1,2,9,5,3,6,6,7,3,2,8,4,3,7,9,5,7,7,4,7,4,9,4,7,0,1,1,1,7,4,0,0,6};

		long result=0l;

		for(int i=0;i<arr.length;i++){
			
			result=result*10+arr[i];

			System.out.println("result :"+result);
		}

		result+=1;

	

		System.out.println("result is :"+result);

		String str=String.valueOf(result);
		//long x= 9876543210;

		//String str=String.valueOf(x);

		arr=new int[str.length()];

		for(int i=0;i<arr.length;i++){
			
			arr[i]=str.charAt(i) - '0';
		}

		for(int i=0;i<arr.length;i++){
			
			System.out.print(arr[i] +" ");
		}

		System.out.println();
	}	
}
