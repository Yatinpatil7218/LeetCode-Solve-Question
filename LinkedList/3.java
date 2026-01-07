
import java.util.*;

class Node{
	
	int data;
	Node next=null;

	Node(int data){
	
		this.data=data;
	}
}

class LinkedList{
	
	Node head=null;

	//void addLast
	//
	void addLast(int data){
		
		Node newNode=new Node(data);
		if(head==null){
			
			head=newNode;
		}

		else{
			
			Node temp=head;

			while(temp.next!=null){
				
				temp=temp.next;
			}

			temp.next=newNode;
		}


	}

	//check palindrom 
	
	boolean palindrome(){
		

		String str="";

		Node temp=head;

		while(temp!=null){
			
			str=str+temp.data;

			temp=temp.next;
		}

		int num=Integer.parseInt(str);
		int check=num;
		int rev=0;
		while(num>0){
			
			int rem=num%10;
			rev=rem+rev*10;
			num=num/10;
		}

		if(rev==check){
			
			return  true;
		}
		else{
			
			return  false;
		}
	}

	//printLL
	
	void printLL(){
		
		if(head==null){
			
			System.out.println("LinkedList is Empyt");
			return ;
		}
		else{
			
			Node temp=head;

			while(temp.next!=null){
				
				System.out.print(temp.data +"->");
				temp=temp.next;
			}

			System.out.println(temp.data);
		}
	}

	public static void main(String[] args){
		
		Scanner sc=new Scanner(System.in);

		LinkedList obj=new LinkedList();
	
		char ch;
		do{
			
			System.out.println("1.addLast");

			System.out.println("2.printLL");
			System.out.println("3.palindrome");

			System.out.println("Enter your choice ?");

			int choice=sc.nextInt();

			switch(choice){
			
				case 1:{
					
					       System.out.println("Enter the data");
					       int data=sc.nextInt();

					       obj.addLast(data);
					       break;



				}

				case 2:{
					
					       obj.printLL();
					       break;
				}

				case 3:{
					
					       boolean ret=obj.palindrome();

					       if(ret){
					       	
						       System.out.println("LinkedList is Palindrome");

					       }
					       else{
					       	
						       System.out.println("Linked List is not palindrome");
					       }
					       break;

				}

				default:{
					
						System.out.println("Wrong choice");
						break;

				}
			}

			System.out.println("Do you hace to continue ?");

			ch=sc.next().charAt(0);
		}while(ch=='Y' || ch=='y');
	}
}
