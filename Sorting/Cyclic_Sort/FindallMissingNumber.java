import java.util.ArrayList;
import java.util.List;

public class FindallMissingNumber {

    public static void main(String[] args) {
        int[] nums = {4,3,2,7,8,3,2,1};
        System.out.println(cyclicSort(nums));
    }

    static List<Integer> cyclicSort(int[] nums)
    {
        ArrayList<Integer> list = new ArrayList<>();
        int i = 0;

        // Cyclic sort
        while(i < nums.length)
        {
            int correctIndex = nums[i] - 1;
            if(nums[i] != nums[correctIndex])
            {
                swap(nums, i, correctIndex);
            }
            else
            {
                i++;
            }
        }

        // Find missing numbers
        for(int j = 0; j < nums.length; j++)
        {
            if(nums[j] != j + 1)
            {
                list.add(j + 1);
            }
        }
        return list;
    }

    static void swap(int[] arr,int first,int second)
    {
        int temp = arr[first];
        arr[first] = arr[second];
        arr[second] = temp;
    }
}
