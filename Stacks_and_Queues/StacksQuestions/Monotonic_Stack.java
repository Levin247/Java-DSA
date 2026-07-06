import java.util.Arrays;
import java.util.Stack;
public class Monotonic_Stack 
{
    public static void main(String[] args)
    {
        System.out.println(Arrays.toString(findNGE(new int[]{4,12,5,3,1,2,5,3,1,2,4,6})));
    }

    public static int[] findNGE(int[] arr)
    {
        int n = arr.length;
        int[] nge = new int[n];

        Stack<Integer> stack = new Stack<>();

        for(int i = n-1; i >= 0; i--)
        {
            while(!stack.isEmpty() && stack.peek() <= arr[i])
            {
                stack.pop();
            }

            if(stack.isEmpty())
            {
                nge[i] = -1;
            }

            else
            {
                nge[i] = stack.peek();
            }

            stack.push(arr[i]);
        }

        return nge;
    }
}
