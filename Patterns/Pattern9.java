public class Pattern9 {
    public static void main(String[] args) {
        pattern9(4);
    }

    static void pattern9(int n)
    {
        n=2*n;
        //Always try to find a realtionship between row,col and n.
        for(int row=0;row<=n;row++)
        {
            for(int col=0;col<=n;col++)
            {
                int atEveryIndex=Math.min(Math.min(row,col),Math.min(n-row,n-col));
                System.out.print(atEveryIndex+" ");
            }
            System.out.println();
        }
    }
}
