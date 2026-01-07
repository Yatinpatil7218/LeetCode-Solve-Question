


	
class Demo{
	
	public static void main(String[] args){
		
		String str="loveleetcode";

			
		for(int i=0;i<str.length();i++){
			
			int flag=0;


			for(int j=i+1;j<str.length()-1;j++){
				
				if(str.charAt(i) == str.charAt(j)){
					
					flag++;

				}
				
			}

			if(flag==0){
				
				System.out.println("The Unique letter :"+str.charAt(i) +" is happen at index :"+i);
				break;
			}
		}
	}
}
