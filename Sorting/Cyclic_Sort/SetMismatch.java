import java.util.Arrays;

public class SetMismatch {
    public static void main(String[] args) {
        int[] arr={2,1,4,2,6,5};
        System.out.println(Arrays.toString(cyclicSort(arr)));
    }

    static int[] cyclicSort(int[] nums)
    {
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
            return new int[]{nums[j],j+1};
        }

        return new int[] {-1,-1};

    }

    static void swap(int[] arr,int first,int second)
    {
        int temp = arr[first];
        arr[first] = arr[second];
        arr[second] = temp;
    }
}


