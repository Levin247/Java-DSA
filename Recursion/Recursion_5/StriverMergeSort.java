import java.util.*;

public class StriverMergeSort 
{

    public static void main(String[] args) 
    {
        int[] arr = {6,3,9,5,2,8};
        mergeSort(arr, arr.length);
        System.out.println(Arrays.toString(arr));
    }

    static void mergeSort(int[] arr, int n) 
    {
        mS(arr, 0, n - 1);
    }

    //This is the recursive function of merge sort.
    static void mS(int[] arr, int low, int high) 
    {
        if (low == high) 
        {
            return;
        }

        int mid = (low + high) / 2;
        mS(arr, low, mid);
        mS(arr, mid + 1, high);
        merge(arr, low, mid, high);
    }


    //Merging happens here.
    static void merge(int[] arr, int low, int mid, int high) 
    {

        ArrayList<Integer> temp = new ArrayList<>();

        // [low..mid]
        // [mid+1..high]

        int left = low;
        int right = mid + 1;

        while (left <= mid && right <= high) 
        {
            if (arr[left] <= arr[right]) 
            {
                temp.add(arr[left]);
                left++;
            } 
            else 
            {
                temp.add(arr[right]);
                right++;
            }
        }

        //If elements are left over in left array side.
        while (left <= mid) {
            temp.add(arr[left]);
            left++;
        }

        //If elements are left over in the right array side.
        while (right <= high) {
            temp.add(arr[right]);
            right++;
        }


        //Here we are copying temp into the array.
        for (int i = low; i <= high; i++) {
            arr[i] = temp.get(i - low);
        }
    }
}
