


class Demo{
	
		
	public static void main(String[] args){
	
		String str="   fly me   to   the moon  ";

		   int count=0;
		   int flag=0;
		   for(int i=str.length()-1;i>=0;i--){
		   	
			   char ch=str.charAt(i);

			   if(ch == ' '){
			   	
				   if(flag==0){
				   	
					   continue;
				   }
				   else{
				   	
					   break;
				   }
			   }

			   else{
			   	
				   count++;
				   flag=1;
			   }
		   }

		   System.out.println("The count is :"+count);

	}
}
