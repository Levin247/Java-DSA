public class Binary_Search {
    public static void main(String[] args) {
        int[] arr={-18,-12,-4,0,2,3,4,15,16,18,22,45,89};// it should be a sorted array for binary search to work.
        int target=22;
        int ans=binarySearch(arr,target);
        System.out.println(ans);
    }
    //Return the Index.
    //Return -1 if element does not exist. 
    static int binarySearch(int[] arr,int target)
    {
        int start =0;
        int end=arr.length-1;

        while(start<=end)
        {
            //Find the middle element
            //int mid=(start+end)/2;
            /*The problem with the int mid=(start+end)/2 is that an integer is of a fixed size. After some amount of 
            value we cannot input an integer.So let's say we take a really large value of start and end then there might be a 
            possibility that the start+end exceeds the range of integer in java, so in thast case we will get an error.So a 
            a better way to do the same thing is:      int mid=start+(end-start)/2      .


            So  int mid=start+(end-start)/2 is a better way to find middle element.*/
            int mid=start+(end-start)/2;

            /**************************************************NOTEBOOK******************************************************* */


            /*Now we need to check whether:
            mid==target
            mid<target
            mid>target

            We can check these in any order but we will check mid==target first because if we find the target then we can return the index
            and we don't need to check the other conditions.
            */


    

            if(target<arr[mid])
            end=mid-1;

            else if(target>arr[mid])
            start=mid+1;

            else
            return mid; // If target == mid then we return middle element. 
            /* Important thing to realise here is that from if, else if and else here pakka else should be reached 
            for the value if found to be returned. Cause it's like a loop meaning it's already in a while loop.So if target 
            exists in the array then at some point else condition where target==arr[mid] will be true and we return the middle
            element as middle element is the target.
            Now if else isn't reached then wkt the target is not found so we then return -1. */            
        }
        return -1; // If target is not found then we return -1.
    }
}

/* See next we will look into Order-Agnostic Binary Search, so basically here we assumed that the array is 
sorted in a Ascending Order. Now what if we don't know that the array is sorted in ascending or descending order
then how do we apply binary search over there.So that will be in Order-Agnostic Binary Search.*/

// The current code is for Ascending order only.