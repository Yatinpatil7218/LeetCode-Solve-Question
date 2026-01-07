

class Demo{

	public static void main(String[] args){
		String s="A man, a plan, a canal: Panama";		
		 String str="";
             String cleaned = s.replaceAll("[^a-zA-Z0-9]", "");
	     System.out.println("cleand"+cleaned);
            String snew=cleaned.toLowerCase();
	     System.out.println("snew "+snew);

	}
}
