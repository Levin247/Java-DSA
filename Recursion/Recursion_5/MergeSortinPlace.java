import java.util.Arrays;

public class MergeSortinPlace
{
    public static void main(String[] args) {
        int[] arr = {5,4,3,2,1};
        mergesortinplace(arr, 0, arr.length);
        System.out.println(Arrays.toString(arr));
    }

    static void mergesortinplace(int[] arr, int start, int end)
    {
        if (end - start == 1) {
            return;
        }

        int mid = start + (end - start) / 2;

        // sort left half
        mergesortinplace(arr, start, mid);

        // sort right half
        mergesortinplace(arr, mid, end);

        // merge both halves
        merge(arr, start, mid, end);
    }

    static void merge(int[] arr, int start, int mid, int end)
    {
        int[] mix = new int[end - start];

        int i = start;
        int j = mid;
        int k = 0;

        
        while (i < mid && j < end)
        {
            if (arr[i] < arr[j]) {
                mix[k++] = arr[i++];
            } else {
                mix[k++] = arr[j++];
            }
        }


        while (i < mid) {
            mix[k++] = arr[i++];
        }

        while (j < end) {
            mix[k++] = arr[j++];
        }

        // copy back to original array
        for (int l = 0; l < mix.length; l++) {
            arr[start + l] = mix[l];
        }
    }
}
