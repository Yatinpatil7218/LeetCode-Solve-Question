
import java.util.*;


class Demo{
		
	int primeNumber(int N){
		
		Map<Integer,Integer> map=new HashMap<Integer,Integer>();
		
		int primecount=0;

		for(int i=2;i<N;i++){
			
			int count=checkPrime(i);
			map.put(i,count);
		}

		for(int i=2;i<N;i++){
			
			if(map.get(i)==2){
				
				primecount++;

			}
		}
		
		System.out.println("The primecount is :"+primecount);
		return primecount;

	}

	int checkPrime(int num){
			
		int count=0;

		for(int i=1;i<=num;i++){
			
			if(num%i==0){
				
				count++;
			}

		}


		//System.out.println("The divisor of number is :"+count);

		return count;
	}
	

	public static void main(String[] args){
			
		int N=10;

		Demo obj=new Demo();

		int primecount=obj.primeNumber(N);

		System.out.println("The Prime number count is :"+primecount);


	}
}
