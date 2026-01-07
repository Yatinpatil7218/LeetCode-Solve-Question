

import java.util.*;
class Demo{
	
	public static void main(String[] args){
		
		List <List<Integer>>obj=new ArrayList<List<Integer>>();
		
		//List<String> name=["Name","Yatin"];

		

		ArrayList A=new ArrayList();

		A.add(50);
		A.add(60);
		A.add(70);

		obj.addAll(A);

		ArrayList obj1=new ArrayList();

		obj1.add(10);
		obj1.add(20);
		obj1.add(30);
		obj1.add(40);

		obj.addAll(obj1);

		

		System.out.println(obj);
		//System.out.println(name);
	}
}
