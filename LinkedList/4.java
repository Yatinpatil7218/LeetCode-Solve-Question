


import java.util.*;


class Demo{
	
	public static void main(String[] args){
		
		ArrayList<Integer> obj=new ArrayList<Integer>();

		obj.add(10);
		obj.add(20);
		obj.add(30);
		obj.add(40);
		obj.add(50);

		System.out.println(obj);

		Iterator cursor=obj.iterator();

		System.out.println(cursor.next());
	}
}
