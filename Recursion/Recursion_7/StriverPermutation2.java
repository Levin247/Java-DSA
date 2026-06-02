import java.util.*;
public class StriverPermutation2 
{
    public static void main(String[] args) 
    {
        int[] nums = {1, 2, 3};

        List<List<Integer>> ans = permute(nums);

        for(List<Integer> list : ans)
        {
            System.out.println(list);
        }
    }

    static List<List<Integer>> permute(int[] nums)
    {
        List<List<Integer>> ans = new ArrayList<>();

        recurPermute(0, nums, ans);

        return ans;
    }

    static void recurPermute(int index, int[] nums,
                             List<List<Integer>> ans)
    {
        if(index == nums.length)
        {
            List<Integer> list = new ArrayList<>();

            for(int i = 0; i < nums.length; i++)
            {
                list.add(nums[i]);
            }

            ans.add(new ArrayList<>(list));
            return;
        }

        for(int i = index; i < nums.length; i++)
        {
            swap(i, index, nums);

            recurPermute(index + 1, nums, ans);

            swap(i, index, nums);
        }
    }

    static void swap(int i, int j, int[] nums)
    {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}

