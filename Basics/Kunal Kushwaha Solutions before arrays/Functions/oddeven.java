import java.util.Scanner;// Prgm No.2:Define a program to find out whether a given number is even or odd.
public class oddeven {
    public static void main(String[] args) {
        // System.out.println(-99/2);
    oddEven();
   
    }
    static void oddEven()
    {
        Scanner in=new Scanner(System.in);     // See we define Scanner here as it is limited to the scope ig.
        System.out.println("Enter a number:");
        int a =in.nextInt();
        in.close();
        if(a%2==0)
        System.out.println(a+" is an Even Number.");
        else
        System.out.println(a+" is an Odd Number.");
    }
}

