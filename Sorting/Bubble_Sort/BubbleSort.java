import java.util.Arrays;

public class BubbleSort
{
    public static void main(String[] args) {
      int[] arr={3,1,5,4,2};
      
      bubblesort(arr);
      System.out.println(Arrays.toString(arr));
    }
    static void bubblesort(int[] arr)
    {
        boolean swapped=false;
        //run the steps n-1 times
        for(int i=0;i<arr.length;i++)
        {
            swapped=false;
            //for each step, max item will come at the last respective index.
            for(int j=1;j<arr.length-i;j++)/*j starts from 1 as j-1 will be 0th index. If jwas =1 then j-1=-1
            which is IndexOutOfBounds .*/
            {// or j<=arr.length-i-1
            //swap if the item is smaller than the prevoius item.

            /* Now thing is that even if the array is sorted like [1,2,3,4,5] still the loops runs 
            continously till the end. W.K.T if the array is sorted then the swapping does not take
            place and so the we use a boolean value to check if the array is sorted or not.  */
            if(arr[j]<arr[j-1])
            {
                int temp=arr[j];
                arr[j]=arr[j-1];
                arr[j-1]=temp;
                swapped=true;
            }
            //if you did not swap for a particular value of i it means that the array is sorted.
            //Hence stop the prgm.
            }
            if(!swapped)// So if swapped value is false then the swapping did not happen and so it breaks.
            {
            break;
            }
        }
        
    }
}