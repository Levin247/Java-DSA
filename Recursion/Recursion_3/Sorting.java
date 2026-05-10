public class Sorting 
{
    public static void main(String[] args) 
    {
        int[] arr = {1, 2, 3, 4, 5};
        System.out.println(isSorted(arr, 0));
    }

    // check if array is sorted using recursion
    static boolean isSorted(int[] arr, int i) 
    {

        if (i == arr.length - 1) 
        {
            return true;
        }

        if (arr[i] > arr[i + 1]) 
        {
            return false;
        }
        
        return isSorted(arr, i + 1);
        //You had a confusion about the datatype of the function, see let your datatype be the answer as we have to keep passing the function(arr,i+1) untill an answer is encountered.  
    }
}
