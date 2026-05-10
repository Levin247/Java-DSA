import java.util.Arrays;

public class SelectionSort {
     public static void main(String[] args) 
     {
      int[] arr={99,45,15,65,44,99,32,12,88,101,8,65,224,76,-344,-933,10};
      
      Selectionsort(arr);
      System.out.println(Arrays.toString(arr));
    }

    static void Selectionsort(int[] arr)
    {
        for(int i=0;i<arr.length;i++)
        {
            //find the maximum item in the remaining array and swap with the correct index.
            int last=arr.length-i-1;
            int maxIndex=getMaxIndex(arr,0,last);

            swap(arr,maxIndex,last);
        }
    }


    static void swap(int[] arr,int first,int second)
    {
        int temp=arr[first];
        arr[first]=arr[second];
        arr[second]=temp;
    }

    static int getMaxIndex(int[] arr,int start,int end)
    {
        int max=start;
        for(int i=start+1;i<=end;i++)
        {
            if(arr[max]<arr[i])
            max=i;
        }
        return max;
    }
}
