public class ceil {
    public static void main(String[] args) {
        int[] arr={2,3,5,9,14,16,18};
        int target=15;
        int ans=ceiling(arr,target);
        System.out.println(ans);
    }
   
    static int ceiling(int[] arr,int target)
    {
        /* So here we are returning the    smallest number>=target    but now imagine there is no number that is
           greater than or equal to the target. What is the largest number in the array is less than the target?
           Meaning what if the target is greater than the greatest number in the array, so in that case there is no ceiling.So if my target element is greater than the element as last index:            */
           if(target>arr[arr.length-1])
           return -1;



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


        return start; // Return arr[start] if you want the element.
    }
}

