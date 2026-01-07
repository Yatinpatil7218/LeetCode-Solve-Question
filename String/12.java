



class Demo{
	

	String reverse(String str){
		
		if(str.length()==0){
			
			return str;
		}

		return reverse(str.substring(1))+str.charAt(0);


	}

	public static void main(String[] args){
		
		String str="Akash";
	
		Demo obj=new Demo();

		String rev=obj.reverse(str);

		System.out.println("The reverse String is :"+rev);
	}
}
