public class Peak_Element {
    public static void main(String[] args) {
        
    }

    public int peakIndex(int[] arr)
    {
        int start=0;
        int end=arr.length-1;

        while(start<end)
        {
            int mid=start+(end-start)/2;
            if(arr[mid]>arr[mid+1])
            //You are in the decreasing part of the array so this arr[mid] is a possible answer but look in the LHS of it.
            //That's why we are not doing end=mid-1 and doing end=mid
            {
                end=mid;
            }
            //Else we are in the ascending part of the array.
            
            else
            {
                start=mid+1;
            }
            //bcuz we know mid+1 element is greater than mid element so mid is not a possible answer.
        }
        //In the end start will be equal to end and will be pointing to the largest number bcuz of the 2 checks.
        return start;// we can return end also as both will point to the same element.
        /*start and end are always trying to find the maximum element in each check hence when they are pointing to just one element then that 
         * is the maximum one.At every point of time for start and end they have the bets possible answer till that time and if we are saying 
         * that only one item is remaining bcuz of our above line then it is the best possible answerr.
          */
    }
}
