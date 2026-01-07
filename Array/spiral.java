



class Demo{
	
	public static void main(String[] args){
	
	
		int arr[][]={{1,2,3},{4,5,6},{7,8,9}};
		int start=0;
		int end=0;

		int N=arr.length;

		while(N >1){
			

			for(int i=0;i<N-1;i++){
				
				System.out.print(arr[start][end]+" ");
				end++;
			}

			

			for(int i=0;i<N-1;i++){
				
				System.out.print(arr[start][end] +" ");
				start++;
			}

			

			for(int i=0;i<N-1;i++){
				
				System.out.print(arr[start][end] +" ");
				end--;

			}

			for(int i=0;i<N-1;i++){
				
				System.out.print(arr[start][end]+" ");
				start--;
			}

			start++;
			end++;

			N=N-2;
		}

		if(N==1){
			
			System.out.print(arr[start][end]);
		}
	}
}
