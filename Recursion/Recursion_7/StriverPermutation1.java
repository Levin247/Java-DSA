import java.util.*;

public class StriverPermutation1 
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
        List<Integer> list = new ArrayList<>();

        boolean[] freq = new boolean[nums.length];

        recurPermute(list, nums, ans, freq);

        return ans;
    }

    static void recurPermute(List<Integer> list, int[] nums,
                             List<List<Integer>> ans, boolean[] freq)
    {
        //Note: Here the default values will be filled for freq array with false.
        if(list.size() == nums.length)
        {
            ans.add(new ArrayList<>(list));
            return;
        }

        for(int i = 0; i < nums.length; i++)
        {
            if(!freq[i])
            {
                list.add(nums[i]);
                freq[i] = true;

                recurPermute(list, nums, ans, freq);

                freq[i] = false;
                list.remove(list.size() - 1);
            }
        }
    }
}




