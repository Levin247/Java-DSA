public class StrictlySortedMatrix {
    public static void main(String[] args) {
        
    }

    //Search in the row provided between the columns provided.
    static int[] binarySearch(int[] matrix, int row,int colStart,int colEnd,int target)
    {
        while(colStart<=colEnd)
        {
            int mid=(colStart)+(colEnd-colStart)/2;
            if(matrix[row][mid]==target)
            return new int[]{row,mid};
            else if(matrix[row][mid]<target)
            {
                colStart=mid+1;
            }
            else
            {
                colEnd=mid-1;
            }
        }
        return new int[]{-1,-1};
    }

    static int[] search(int[][] matrix, int target)
    {
        int rows=matrix.length;
        int cols=matrix[0].length;//Be cautious over here as matrix may be empty.

        if(rows==1)
        {
            return binarySearch(matrix,0,0,cols-1,target);
        }

        int rowStart=0;
        int rowEnd=rows-1;
        int colMid=cols/2;
        //Run the loop till 2 rows are remaining.
        while(rowStart<(rowEnd-1))//While this is true it will have more than 2 rows.
        {
            int mid=rowStart+(rowEnd-rowStart)/2;

            if(matrix[mid][colMid]==target)
            return new int[]{mid,colMid};
            
            else if(matrix[mid][colMid]<target)


        }
    }
}
