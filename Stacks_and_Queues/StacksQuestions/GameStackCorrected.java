import java.util.*;

public class GameStackCorrected 
{
    public static void main(String[] args) 
    {

        Scanner in = new Scanner(System.in);

        int t = in.nextInt();

        while (t-- > 0) 
        {

            int n = in.nextInt();
            int m = in.nextInt();
            int x = in.nextInt();

            int[] a = new int[n];
            int[] b = new int[m];

            for (int i = 0; i < n; i++) 
            {
                a[i] = in.nextInt();
            }

            for (int i = 0; i < m; i++) 
            {
                b[i] = in.nextInt();
            }

            System.out.println(twoStacks(x, a, b));
        }

        in.close();
    }

    static int twoStacks(int x, int[] a, int[] b) 
    {
        return twoStacks(x, a, b, 0, 0) - 1;
    }

    private static int twoStacks(int x, int[] a, int[] b, int sum, int count) 
    {

        if (sum > x) 
        {
            return count;
        }

        //Like if both are empty at that time return the count itself.
        if (a.length == 0 && b.length == 0) 
        {
            return count;
        }


        if (a.length == 0)
        {
            return twoStacks(x, a, Arrays.copyOfRange(b, 1, b.length), sum + b[0], count + 1);
        }


        if (b.length == 0)
        {
            return twoStacks(x, Arrays.copyOfRange(a, 1, a.length), b, sum + a[0], count + 1);
        }


        int ans1 = twoStacks(x, Arrays.copyOfRange(a, 1, a.length), b, sum + a[0], count + 1);

        int ans2 = twoStacks(x, a, Arrays.copyOfRange(b, 1, b.length), sum + b[0], count + 1);

        return Math.max(ans1, ans2);
    }
}