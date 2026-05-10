public class Linear_SearchCode // How do you Re-Factor here meaning change one symbol and it happens for the whole code.
{
    /*********************************************NOTEBOK*********************************************** */
    public static void main(String[] args)
    {
        int[] nums={23,45,1,2,8,19,-3,16,-11,28};
        int target=19;
        int ans=LinearSearch(nums,target);
        System.out.println(ans);
        int ans2=LinearSearch2(nums,target);
        System.out.println(ans2);
    }
    // Search in the Array. We are going to return the index if item is found else we are gonna return -1.
    static int LinearSearch(int[] arr, int target)
    {
        if(arr.length==0)
        return -1;
        
        //Run a for loop
        for(int index=0;index<arr.length;index++)
        {
        //Check for element at every index == target
        int element=arr[index];
        if(element ==target)
        return index;/*So thing is that here I'm returning the index so I can't use enhanced for loop as my index is being worked 
                   upon here so I can't use the enhanced for loop meaning I'm returning the index right so,basically when I'm returning 
                   my index it is being worked upon right so*/
        }
        return -1;// This statement will excecute if none of the return statemenets above have executed and hence the target is not found.
        // See my main purpose of returning -1 here is bcuz I know that -1 will never be an index.
    }

// Search the target and return the element itself.

static int LinearSearch2(int[] arr, int target)
    {
        if(arr.length==0)
        return -1;
    
        /*for(int index=0;index<arr.length;index++)// Since here as we are not making use of the index we can use the enhnaced for loop. 
        {
        int element=arr[index];
        if(element ==target)
        return element;*/

        for(int element:arr)// This is the Enhanced for loop.
        if(element==target)
        return element;

                          /*return -1;  Thing here is that we won't return -1 here because as -1 can be an element in the array so we return 
                            Integer.MAX_VALUE. See here -1 can be an element so I can't return -1 as it can be a value in the array.*/
        return Integer.MAX_VALUE;
    } 


    
    /* When using Enhnaced for loop remember to not play with the index. Meaning if your using enhanced for loop do not play with the index 
     meaning do not use the index at all for it. When using the normal for loop you can use the index and work with it but when using 
     the enhanced for loop do not use the index at all.*/


static boolean LinearSearch3(int[] arr, int target)//
    {
        if(arr.length==0)
        return false;
    
        /*for(int index=0;index<arr.length;index++)// Since here as we are not making use of the index we can use the enhnaced for loop. 
        {
        int element=arr[index];
        if(element ==target)
        return element;*/

        for(int element:arr)// This is the Enhanced for loop.
        if(element==target)
        return true;

                         
        return false;
    } 

}


    // My Doubt is how is returning Integer.MAX_VALUE making sense ?





