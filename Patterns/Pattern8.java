public class Pattern8 {
    public static void main(String[] args) {
        pattern8(5);
    }

    static void pattern8(int n)
    {
        //Whenever there are nuber pattern's start from 1 as then you can use the row no itself.
        for(int row=1;row<=2*n;row++)
        {

            int c=row>n?2*n-row:row;
            for(int space=0;space<n-c;space++)
            {
                System.out.print("  ");
            }
            for(int col=c;col>=1;col--)
            {
                System.out.print(col+" ");
            }

            for(int col=2;col<=c;col++)
            {
                System.out.print(col+" ");
            }
            System.out.println();
        }
    }
}
