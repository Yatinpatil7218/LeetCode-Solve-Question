

class Demo{
		
		void setZero(int arr[][]){
			
			if(arr.length==0){
				
				return ;
			}
			int row=0;
			int col=0;

			int flag=-1;
			for(int i=0;i<arr.length;i++){
				
				for(int j=0;j<arr.length;j++){
					
					if(arr[i][j]==0){
						
						row=i;
						col=j;
						zero(arr,row,col);
					

						

					}

				}

				i=arr.length;
				
					
			}


	

		}


		void zero(int arr[][],int row,int col){
				
			//row set
			System.out.println("row is "+row);
			System.out.println("col is "+col);
			for(int j=0;j<arr.length;j++){
				
				arr[row][j]=0;
			}

			//colum set

			for(int j=0;j<arr.length;j++){
				
				arr[j][col]=0;
			}

		}

	public static void main(String[] args){
		
		int arr[][]={{0,2,0},{4,5,6},{7,8,9}};

		Demo obj=new Demo();
		System.out.println("Print the real matrix");


                for(int i=0;i<arr.length;i++){

                        for(int j=0;j<arr.length;j++){

                                System.out.print(arr[i][j] +" ");

                        }

                        System.out.println();
                }

		obj.setZero(arr);

		System.out.println("Print the Final ");

		for(int i=0;i<arr.length;i++){
			
			for(int j=0;j<arr.length;j++){
				
				System.out.print(arr[i][j] +" ");

			}

			System.out.println();
		}
	}
}
