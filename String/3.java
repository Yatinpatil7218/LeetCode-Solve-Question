import java.util.*;


//Implement the Linkedlist and check the which number is Amstrong

class Node{
	
	int data;
	Node next=null;

		
	Node(int data){
		
		this.data=data;
	}
}


class LinkedList{
	
	Node head=null;

	//addLast
	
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

	//Amstrong number
	

	int amstrong=-1;
	int amStrong(){
		

		if(head==null){
			
			System.out.println("LinkedList is Empty");
			return -1;
		}
		else{
			
			Node temp=head;
			
			while(temp!=null){
				int digit=0;

				int num1=temp.data;
				int num2=num1;
				int num3=num1;
				//int amstrong=-1;
				while(num2>0){
					
					digit++;
					num2=num2/10;
				}

				System.out.println("digit is :"+digit);

				int sum=0;

				while(num3>0){
					
					int rem=num3%10;

					int mul=1;
					for(int i=1;i<=digit;i++){
						
						mul=mul*rem;	
					}

					sum=sum+mul;
					num3=num3/10;
				}

				if(sum==num1){
					
					System.out.println("Amstroing number is :"+temp.data);
				
					amstrong=temp.data;
					return  temp.data;
				}
				
				temp=temp.next;
			}
		}

		if(amstrong!=-1){
			
			return amstrong;
		}
		else{
			
			return -1;
		}
	}

	//printLinkedList
	
	void printLL(){
		
		if(head==null){
			
			System.out.println("LinkedList is Empty");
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
		
		LinkedList obj=new LinkedList();
		Scanner sc=new Scanner(System.in);
		char ch;
		do{
			
			System.out.println("1.addLast");

			System.out.println("2.printLL");
			System.out.println("3.Amstrong");

			System.out.println("Enter youe choice ?");

			int choice=sc.nextInt();

			switch(choice){
				
				case 1:{
					
					       System.out.println("Enter the Data");
					       int data=sc.nextInt();

					       obj.addLast(data);
					       break;
				}

				case 2:{
					
					       obj.printLL();
					       break;
				}

				case 3:{
					
					      int data= obj.amStrong();

					      if(data!=-1){
					      	
						      System.out.println("Amstrong number is :"+data);
					      }
					      else{
					      	
					      		System.out.println("Amstrong number is Not found");	      
					      }

					      break;


				}

				default:{
					
						System.out.println("Wrong choice ");
						break;
				}
			}

			System.out.println("Do you have to conitune?");
			ch=sc.next().charAt(0);

			

		}while(ch=='Y' || ch=='y');
	}
}
