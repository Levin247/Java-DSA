public class justbinarysearch 
{
     static int binarySearch(int[] arr, int target) 
     {
        int start = 0;
        int end = arr.length - 1;

        while (start <= end) 
        {
            int mid = start + (end - start) / 2;

            if (target < arr[mid])
                end = mid - 1;
            else if (target > arr[mid])
                start = mid + 1;
            else // That then means that they are equal.
                return mid;
        }

        return -1;
    }
}

