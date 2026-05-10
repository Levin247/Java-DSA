public class SearchinRange {
    public static void main(String[] args) {
        /**********************************NOTEBOOK*********************************************** */
        int[] arr={18,12,-7,3,14,28};
        int target=14;
        System.out.println(LinearSearch(arr, target,1,4));
    }

    static int LinearSearch(int[] arr, int target, int start, int end)
    {
        if(arr.length==0)
        return -1;
        
        for(int index=start;index<=end;index++)// end is inclusive here.
        {
        int element=arr[index];
        if(element == target)
        return index;
        }
        return -1;
    }
}
