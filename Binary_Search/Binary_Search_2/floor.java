public class floor {//Dry Run this Code.
    public static void main(String[] args) {
        int[] arr={2,3,5,9,14,16,18};
        int target=1;// Note Very Important:
        /* In ceiling we have to return -1 if the greatest element in the array arr is+ less than the target element
        but in flooring we don't have to do that as the smallest element in arr is greater than the target as
        then end becomes -1 and we return end which is -1 as end= mid-1 and mid is at the 0th index(2) in the last step 
        so end=mid-1 => end=0-1 => end=-1
        so we return end which is -1 so no need to return -1 explicitly.
         */
        int ans=flooring(arr,target);
        System.out.println(ans);
    }
   
    //To find the greatest number that is less than or equal to the target Number.
    static int flooring(int[] arr,int target)
    {
        int start =0;
        int end=arr.length-1;

        while(start<=end)
        {
            int mid=start+(end-start)/2;
            if(target<arr[mid])
            end=mid-1;

            else if(target>arr[mid])
            start=mid+1;

            else
            return mid;       
        }
        return end;  // Return arr[end] if you want the element.
    }
}
