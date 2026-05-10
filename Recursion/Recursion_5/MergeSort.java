import java.util.Arrays;

public class MergeSort
{
    //See Notebook: 
    public static void main(String[] args) {
        int[] arr={5,4,3,2,1};

        /* Here the original array is not being modified but a new array containing the same elements but in a sorted order is being returned. 
        
        If we wanted to return the old array then 
        we do:
        arr=mergesort(arr). */
        int[] ans=mergesort(arr);
        System.out.println(Arrays.toString(ans));
    }

    static int[] mergesort(int[] arr)
    {
        if(arr.length==1)
        {
            return arr;
        }
        
        int mid=arr.length/2;


        //So this left and roght meaning we are creating new objects for every fucntion call.Original array is not being modified.
        int[] left=mergesort(Arrays.copyOfRange(arr,0,mid));
        /*This copies the specified range into a new array.So new array is being created and it's being passed in the recursive calls.*/
        /*So the original array is not being sorted.*/
        int[] right=mergesort(Arrays.copyOfRange(arr,mid,arr.length));

        return merge(left,right);
    }

    static int[] merge(int[] first,int[] second)
    {
        int[] mix=new int[first.length+second.length];

        int i=0;
        int j=0;

        int k=0;

        while(i<first.length && j<second.length)
        {
            if(first[i]<second[j])
            {
                mix[k]=first[i];
                i++;
            }
            else
            {
                mix[k]=second[j];
                j++;
            }
            k++;
        }
        /*It may be possible that one of the arrays is not complete.*/
        //Add all the remaining elements in the array.
        //Copy the remaining elements.
        while(i<first.length)
        {
            mix[k]=first[i];
            i++;
            k++;
        }

        while(j<second.length)
        {
            mix[k]=second[j];
            j++;
            k++;
        }
        return mix;
    }
}