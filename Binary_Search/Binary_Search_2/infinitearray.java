public class infinitearray {
    public static void main(String[] args) {
       int[] arr={3,5,7,9,10,90,100,130,140,160,170};
       int target=10;
       System.out.println(ans(arr, target));
    }


    static int ans(int[] arr, int target)
    {
        //First find the range.
         //We start with the window of size 2.
        int start=0;
        int end=1;

        //Condition for the target to lie in the range:
        //********************NOTEBOOK*******************************/

        while(target>arr[end])
        {
            int newStart=end+1;
            //double the window:
            //end=previous end+ sizeofwindow*2
            //sizeofwindow=(end-start+1)
            end=end+(end-start+1)*2;
            start=newStart;
        }
        return binarySearch(arr, target, start, end);

    }



    static int binarySearch(int[] arr, int target,int start,int end) {
        
        while (start <= end) {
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

