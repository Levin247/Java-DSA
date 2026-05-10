public class FindDuplicate 
{
    public static void main(String[] args) 
    {
        int[] arr = {1,3,4,2,2};
        System.out.println(cyclicSort(arr));
    }

    static int cyclicSort(int[] arr) {
        int i = 0;
        while (i < arr.length) 
        {

            if (arr[i] != i + 1) 
            {
                int correctIndex = arr[i] - 1;

                if (arr[i] != arr[correctIndex]) 
                {
                    swap(arr, i, correctIndex);
                } else 
                {
                    return arr[i];   // this is the duplicate
                }
            } 
            
            else 
            {
                i++;
            }
        }
        return -1;  // default if no duplicate found
    }

    static void swap(int[] arr, int first, int second) {
        int temp = arr[first];
        arr[first] = arr[second];
        arr[second] = temp;
    }
}
