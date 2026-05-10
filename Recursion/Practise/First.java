import java.util.Scanner;

//Print 1 to N
public class First {

    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter a Number:");
        int n=in.nextInt();
        print(n);
    }

    static void print(int n)
    {
        if(n==0)
        {
            return;
        }

        print(n-1);// If I do n-- then n will itself change like n-- => n=n-1 right but here I'm just putting n-1 so n doesn't change.
        System.out.print(n+" ");
    }

}