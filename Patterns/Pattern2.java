public class Pattern2 {
    public static void main(String[] args) {
        pattern3(4);
        pattern(4);
    }

    static void pattern3(int n)
    {
        for(int row=1;row<=n;row++)
        {
            for(int col=1;col<=n+1-row;col++)
            {
                System.out.print("* ");
            }
            System.out.println();
        }
    }


    static void pattern(int n)
    {
        for(int row=0;row<n;row++)
        {
            for(int col=0;col<n-row;col++)
            {
                System.out.print("* ");
            }
            System.out.println();
        }
    }


    
}
