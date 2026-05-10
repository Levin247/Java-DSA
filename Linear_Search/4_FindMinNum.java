public class FindMinNum {
    public static void main(String[] args) {
        int[] arr={18,12,-7,3,14,28};
        System.out.println(min(arr));
    }

    // Return the Minimum value in the array.
    static int min(int[] arr)
    {
    /************************************NOTEBOOK*********************************************************/
    int ans=arr[0];
    if(arr.length!=0)// Checking if it is not an empty Array.
    {
        for(int i=1;i<arr.length;i++)
        if(ans>arr[i])
        ans=arr[i];
    }
    return ans;
   }
}
