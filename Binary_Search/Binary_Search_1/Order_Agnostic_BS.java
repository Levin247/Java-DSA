public class Order_Agnostic_BS { /*We don't know whether the array is sorted in ascending or descending so then we apply the 
Order-Agnostic Binary Search. */
    public static void main(String[] args) {
        int[] arr={-18,-12,-4,0,2,3,4,15,16,18,22,45,89};// Ascending Order Array.
        int[] ary={99,80,75,22,11,10,5,2,-3};// Descending Order Array.
        int target=22;
        int ans=OrderAgnosticBS(arr, target);
        int ans1=OrderAgnosticBS(ary, target);
        System.out.println(ans);
        System.out.println(ans1);
    }
    static int OrderAgnosticBS(int[] arr, int target)
    {
        int start=0;
        int end=arr.length-1;

        //Find whether the array is sorted in Ascending or Descending Order.
        /*boolean isAscen;
        if(arr[start]<arr[end])
        isAscen=true;
        else
        isAscen=false;*/
        /*Note: Now this arr[start]<arr[end] is an expression which gives either true or false. So 
        boolean isAscen is also to hold true or false. So I can directly put it there itself right.
         */

         boolean isAscen=arr[start]<arr[end];

        while(start<=end)
        {
            int mid=start+(end-start)/2;

            /* See now I have three condition right for either Ascending order or Descending Order.So 
            in those three only one is common which is arr[mid]==target.So I'll write the common condition.
            first.*/

            
            if(arr[mid]==target) // Same condition for Ascending and Descending orders.
            return mid;


            if(isAscen)
            {
            if(target<arr[mid])
            end=mid-1;

            //else if(target>arr[mid])//Can be made to else.
            else
            start=mid+1;
            }
            else
            {
            if(target>arr[mid])
            end=mid-1;

            //else if(target<arr[mid])// Can be made to else.
            else
            start=mid+1; 
        }
        return -1;
    }
    }
}

