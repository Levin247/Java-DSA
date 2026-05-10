public class RoatatedBinarySearch {
    public static void main(String[] args) {
        int[] arr={5,6,7,8,9,1,2,3};
        System.out.println(Search(arr,4,0,arr.length-1));
    }

    static int Search(int[] arr,int target,int start,int end)
    {
        if(start>end)
        {
            return -1;
        }
        int mid=start+(end-start)/2;

        //Case 1:
        if(arr[mid]==target)
        {
            return mid;
        }



        
        //Case 2:
        if(arr[start]<=arr[mid])
        {
            if(target>=arr[start]&&target<=arr[mid])
            {
                return Search(arr, target, start, mid-1);
            }
            else
            {
                return Search(arr, target, mid+1, end);
            }

        }





        //Case 3:
        if(target>=arr[mid]&&target<=arr[end])
        {
            return Search(arr, target, mid+1, end);
        }
        else
        {
            return Search(arr, target, start, mid-1);
        }
    }
}
