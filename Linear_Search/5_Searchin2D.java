import java.util.Arrays;
public class Searchin2D {
    public static void main(String[] args) {
        int[][] arr={
                     {23,4,1},
                     {18,12,3,9},
                     {78,99,34,56},
                     {18,12}
        };
        int target=56;
        int[] ans=search(arr,target);// Format of the return value will be like {row,column}
        System.out.println(Arrays.toString(ans));  
        System.out.println("Maxium: "+max(arr));

        System.out.println(Integer.MIN_VALUE);// This is the minimum value of an integer that Java can hold.
    }
    static int[] search(int[][] arr, int target)
    /******************************************NOTEBOOK********************************************** */
    {
        for(int row=0;row<arr.length;row++)
        for(int col=0;col<arr[row].length;col++)
        if(arr[row][col]==target)
        return  new int[]{row,col};// We can't do like:  return {row,col};
        /* I didn't undertsand this part so ask ChatGPT. So it's like the array which I'm returning is not declared so 
        we are creating an object by using the new keyword.*/

        return new int[]{-1,-1};
    }

    static int max(int[][] arr)
    {
        int max=Integer.MIN_VALUE;// I can do this also: int max=arr[0][0];
        for(int[] ints:arr)
        for(int element:ints)
        if(element>max)
        max=element;

        return max;
        /*****************************************NOTEBOOK*************************************** */
    }

}

