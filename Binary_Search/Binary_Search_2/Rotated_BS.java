public class Rotated_BS {
    public static void main(String[] args) {
        int[] arr = {4, 5, 6, 7, 0, 1, 2};
        int target = 0;
        System.out.println(search(arr, target)); // Calling search instead of just findPivot
    }

    static int search(int[] arr, int target) {
        int pivot = findPivot(arr);
        //If we did not find a pivot it means the array is not rotated.
        if(pivot == -1) {
            //Just do normal Binary Search
            return binarySearch(arr, target, 0, arr.length - 1);
        }
        
        //If pivot is found then we have found 2 ascending sorted arrays.
        if(arr[pivot] == target) // If pivot itself is the target
            return pivot;

        else if(target >= arr[0]) // If target lies in left sorted array
            return binarySearch(arr, target, 0, pivot - 1);

        else // If target lies in right sorted array
            return binarySearch(arr, target, pivot + 1, arr.length - 1);
    }

    static int binarySearch(int[] arr, int target, int start, int end) {
        // Removed re-declaration of start/end, now using passed values
        while(start <= end) {
            int mid = start + (end - start) / 2;

            if(target < arr[mid])
                end = mid - 1;
            else if(target > arr[mid])
                start = mid + 1;
            else // That then means that they are equal.
                return mid;
        }

        return -1;
    }

    
    //This will not work for duplicate values.
    static int findPivot(int[] arr) {
        int start = 0;
        int end = arr.length - 1;

        while(start <= end) {
            int mid = start + (end - start) / 2;
            //Those 4 cases : a,b,c-1.,2 .

            // Case 1: pivot point found where current element > next element
            if(mid < end && arr[mid] > arr[mid + 1]) // So see in some scenario think that mid points to the end value then if I do mid+1 it becomes array out of bounds so we should always check if mid<end  
                return mid;

            // Case 2: pivot point found where current element < previous element
            else if(mid > start && arr[mid] < arr[mid - 1]) // Same way here mid should be greater than start.  
                return mid - 1;

            // Case 3: If mid element is less than or equal to start, pivot must be on left
            else if(arr[mid] <= arr[start]) {
                end = mid - 1;
            }

            // Case 4: pivot is on right
            else {
                start = mid + 1;
            }
        }
        return -1; // pivot not found (array not rotated)
    }

    //Thing is that instead of doing all 3 methods we can do it using recursion.
}
