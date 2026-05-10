import java.util.*;

public class StriverSubsequence
{
    public static void main(String[] args) 
    {
        int[] arr = {3, 1, 2};
        int n = arr.length;
        

        ArrayList<Integer> list = new ArrayList<>();
        printF(0, list, arr, n);
    }
    
    public static void printF(int ind, ArrayList<Integer> list, int[] arr, int n) 
    {

        // base case
        if (ind == n) 
        {
            if (list.size() == 0) 
            {
                System.out.println("{}");
            } 
            else 
            {
                System.out.println(list);
            }
            return;
        }

        
        // PICK
        list.add(arr[ind]);
        printF(ind + 1, list, arr, n);

        // BACKTRACK
        list.remove(list.size() - 1);

        // NOT PICK
        printF(ind + 1, list, arr, n);
    }

    
}