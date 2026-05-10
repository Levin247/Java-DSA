import java.util.Scanner;
public class factorsofnum {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter a number:");
        int n=in.nextInt();
        System.out.print("Factors of "+n+" :");
                                                  /*  See now we can't take input of negative values or numbers as we won't get an output.
                                                  So we need to take the absolute value of it and we can do that using Math.abs(n)*/
        if(n<0)
        n=Math.abs(n);
        for(int i=1;i<=(int)Math.sqrt(n);i++)
        {
            if(n%i==0)
            {
            System.out.print(i+" "); // the problem here is duplicates gets printed for this logic.
            if(n/i!=i)
            System.out.print((n/i)+" ");

        }
        in.close();
    }
}
}
