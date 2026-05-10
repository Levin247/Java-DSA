import java.util.Scanner;

public class Second {
    
    //Print N to 1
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
        System.out.print(n+" ");
        print(n-1);
    }
}
