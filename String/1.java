


class Demo{
	
	public static void main(String[] args){
		
		String str1="sadnotsad";

		String str2="sad";

		int i=0;
		int j=str2.length();
		int index=-1;
		while(j<str1.length()){
			

		String 	str=str1.substring(i,j);

			if(str.equals(str2)){
				
				index=i;
				break;
			}
			i++;
			j++;
		}

		System.out.println("Index is :"+index);
	}
}
