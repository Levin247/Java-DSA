import java.util.Arrays;

public class Justbubble{
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        bubblesort(arr);
        System.out.println(Arrays.toString(arr));
    }

    static void bubblesort(int[] arr) {
        boolean swapped;
        // run the steps n-1 times
        for (int i = 0; i < arr.length; i++) {
            swapped = false;
            // for each step, the max item will come at the last respective index
            for (int j = 1; j < arr.length - i; j++) {
                // swap if the current item is smaller than the previous item
                if (arr[j] < arr[j - 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j - 1];
                    arr[j - 1] = temp;
                    swapped = true;
                }
            }

            // if no swapping happened, array is already sorted → stop early
            if (!swapped) {
                break;
            }
        }
    }
}
