
import java.util.*;


class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {


        ArrayList obj=new ArrayList();

        Set<Integer> set=new HashSet();

        int i=0;
        int j=0;
        int N=matrix.length;

        while(N>1){

            for(int x=0;x<N-1;x++){
                set.add(matrix[i][j]);
                j++;
            }

             for(int x=0;x<N-1;x++){
                set.add(matrix[i][j]);
                i++;
            }

             for(int x=0;x<N-1;x++){
                set.add(matrix[i][j]);
                j--;
            }

             for(int x=0;x<N-1;x++){
                set.add(matrix[i][j]);
                i--;
            }

            i++;
            j++;
            N=N-2;


        }

        if(N==1){
            set.add(matrix[i][j]);
        }



	Iterator cursor=set.iterator();

	while(cursor.hasNext()){
		
		obj.add(cursor.next());
	}

        return obj;

    }

    public static void main(String[] args){

        int arr[][]={{1,2,3},{4,5,6},{7,8,9}};

        Solution obj=new Solution();

        List<Integer> Al=obj.spiralOrder(arr);

        System.out.println(Al);
    }
}
