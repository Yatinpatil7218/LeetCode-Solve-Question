


class Demo{
	
	public static void main(String[] args){
		
		int arr[]= {-1,3,2,0};

		for(int i=0;i<arr.length;i++){
			
			for(int j=0;j<arr.length;j++){
				
				for(int k=0;k<arr.length;k++){
					
					if(i<j && j<k){
						
					if(arr[i]<arr[k] && arr[k]<arr[j]){
						
						System.out.print(arr[i] +" "+arr[j] +" "+arr[k] +" ");	
						System.out.println();

					}
					}
				}
				//System.out.println();
			}
		}
	}
}
