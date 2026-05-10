import java.util.Arrays;
public class JustBubbleSort 
{    
    public static void main(String[] args) 
    {
        int[] arr = {5,4,3,2,1};
        bubble(arr, arr.length - 1, 0, false);
        System.out.println(Arrays.toString(arr));
    }

    static void bubble(int[] arr, int r, int c, boolean swapped) 
    {
        if (r == 0) 
        {
            return;
        }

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

        else 
        {
            if (!swapped)
            {
                return;
            }
            bubble(arr, r - 1, 0, false);
        }
    }
}
