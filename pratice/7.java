

class Demo{
	
	public static void main(String[] args){
		
		String str="   fly me   to   the moon  ";
		 String s=str.trim();

		 System.out.println("string is :"+s);
        	int count=0;

        	for(int i=s.length()-1;i>=0;i--){

            		char  ch=s.charAt(i);

            		if(ch ==' '){
                		
				System.out.println("The count is :"+count);

            		}	
            		else{
                	count++;
            		}
        	}
	}
}
