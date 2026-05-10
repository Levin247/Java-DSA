import java.util.Arrays;// This Prgm does not give correct output.
public class maxitem {
    public static void main(String[] args) {
        int[] arr={1,3,23,9,18};
        System.out.println(max(arr));
        reverse(arr);
        System.out.println(Arrays.toString(arr));
    }
    //Imagining array is not empty.Kunal told if array is empty use Integer.MIN_VALUE:
    static int max(int[] arr)
    {
        //******************************NOTEBOK************************************* */
        int maxVal=arr[0];
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]>maxVal)
            maxVal=arr[i];
        }
        return maxVal;
    }
    /*If there is a start and end so do this
    static int maxRange(int[] arr,int start, int end)
    {
        if(end>start)          // Edge Case
        return -1;
        if(arr==null)   Or     if(arr.length==0)        // Ask why are we returning -1.
        return -1;             return -1;



        int maxVal=arr[start];
        for(int i=start;i<=end;i++)
        {
            if(arr[i]>maxVal)
            maxVal=arr[i];
        }
        return maxVal;
    }*/

    //Reversing the array

static void swap(int[] arr,int index1, int index2) 
    {
        int temp=arr[index1];
        arr[index2]=arr[index2];
        arr[index2]=temp;
    }

    static void reverse(int[] arr)
    {
        //******************************Notebok************************************* */
        int start=0;
        int end=arr.length-1;
        while(start<end)
        {
            swap(arr,start,end);
            start++;
            end--;
        }



    }

    // *********This is called two pointer method as start is pointing to the first element and end is pointing towards the last element.

    
    
}
