public class Firstandlastpos {
    public static void main(String[] args) {
    Firstandlastpos obj = new Firstandlastpos();
    int[] nums = {5, 7, 7, 8, 8, 10};
    int target = 8;
    int[] result = obj.searchRange(nums, target);
    System.out.println("Start: " + result[0] + ", End: " + result[1]);
    }
    
    public int[] searchRange(int[] nums,int target)
    {
        int[] ans={-1,-1};
        //Check for first occurence of target first.
        ans[0]=search(nums,target,true);

        if(ans[0]!=-1)
        {
        ans[1]=search(nums, target, false);
        }
        return ans;
    }


    //This function just returns the index value of target. We are putting The BS in a fucntion as we will have have to run it twice.
    int search(int[] nums, int target,boolean findStartIndex)
    {
        int ans=-1;
        int start =0;
        int end=nums.length-1;

        while(start<=end)
        {
            int mid=start+(end-start)/2;

            if(target<nums[mid])
            end=mid-1;

            else if(target>nums[mid])
            start=mid+1;

            else{
            //Potential ans is found
            ans=mid;
            if(findStartIndex)
            end=mid-1;
            else
            start=mid+1;       
        }
    }
    return ans;
    }
}

