import java.util.Arrays;

public class BubbleSort {
    public static void main(String[] args) {
        int[] arr = {4, 3, 2, 1};
        bubble(arr, arr.length - 1, 0, false);
        System.out.println(Arrays.toString(arr));
    }


    //r = last index of the unsorted pass.
    //c = current index in this pass.
    static void bubble(int[] arr, int r, int c, boolean swapped) 
    {

        // base case: Reached when all passes are done.
        //When only one element remains.
        //This is equivalent to outer loop ending.
        if (r == 0) {
            return;
        }

        // inner pass
        //This is equivalent to inner loop like comapring arr[c] and arr[c+1].
        //End of one pass is when c=r and at that time we enter else.
        if (c < r) 
        {
            if (arr[c] > arr[c + 1]) 
            {
                int temp = arr[c];
                arr[c] = arr[c + 1];
                arr[c + 1] = temp;

                swapped = true;
            }
            bubble(arr, r, c + 1, swapped);
        }


        // pass finished → go to next pass
        else 
        {
            // optimization: if no swaps happened, array is sorted
            if (!swapped) 
            {
                return;
            }

            bubble(arr, r - 1, 0, false);
        }
    }
}
