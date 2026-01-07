

class Demo{
	
	public static void main(String[] args){
		
		String arr[]={"flower","flow","flight"};

		String str=arr[0];

		String sub=str.substring(0,2);
		int count=1;

		System.out.println("The subString is :"+sub);

		for(int i=1;i<arr.length;i++){
			
			String temp=arr[i];
			String tempsub=temp.substring(0,2);
				
			if(sub.equals(tempsub)){
				
				count++;
			}

		}


		System.out.println("The count is:"+count);

		if(count==arr.length){
			
			System.out.println("The longest Prefix is exit");
		}
		else{
			System.out.println("The longest Prefix is not  exit");
		
		}
	}
}
