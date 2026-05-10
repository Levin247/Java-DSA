import java.util.Arrays;

public class StriverQuickSort 
{
    public static void main(String[] args) 
    {
        int[] nums = {4, 6, 4, 2, 9, 2, 1, 8, 7, 3, 5, 3};

        quickSort(nums);

        System.out.println(Arrays.toString(nums));
    }

    public static void quickSort(int[] nums) 
    {
        qS(nums, 0, nums.length - 1);
    }

    public static void qS(int[] nums, int low, int high) 
    {
        if (low < high) 
        {
            int partitionIndex = partition(nums, low, high);
            qS(nums, low, partitionIndex - 1);
            qS(nums, partitionIndex + 1, high);
        }
    }

    public static int partition(int[] nums, int low, int high) 
    {
        int pivot = nums[low];
        int i = low, j = high;

        while (i < j) 
        {

            while (nums[i] <= pivot && i <= high - 1) 
            {
                i++;
            }

            while (nums[j] > pivot && j >= low + 1) 
            {
                j--;
            }

            if (i < j) 
            {
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
            }
        }

        int temp = nums[low];
        nums[low] = nums[j];
        nums[j] = temp;

        return j;
    }
}