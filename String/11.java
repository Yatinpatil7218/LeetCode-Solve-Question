


class Demo{
		
	void reverseString(String str){
		
		int flag=0;
		
		String whole="";
			
		String demo="";
		for(int i=str.length()-1;i>=0;i--){
			
			if(str.charAt(i)==' ' ){
				
				if(flag==0){
					
					System.out.println("i is :"+i);
					continue;
				}	
				else{
					
					String rev=reverse(demo);
					System.out.println("The rev is :"+rev);
					whole=whole+rev+" ";
					
					demo="";
					//System.out.println("i is :"+i);

				}

			}
		

			else{
			
				demo=demo+str.charAt(i);	
				flag=1;
				System.out.println("demo is "+demo);

			}
		}

		String rev=reverse(demo);
		whole=whole+rev;
		

		System.out.println("The whole String is :"+whole);
	}

	String reverse(String str){
		
		if(str.length()==0){
			
			return str;
		}

		return  reverse(str.substring(1)) + str.charAt(0);
	}
	public static void main(String[] args){
		
		
		Demo obj=new Demo();

		String str= "the sky is blue";

		System.out.println(str.length());

		obj.reverseString(str);
	}
}
