import java.util.Scanner; // Prgm No.5:Take 2 numbers as input and print the largest number.
public class LargestNum {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter two Numbers:");
        int a =in.nextInt();
        int b=in.nextInt();
        in.close();
        System.out.println("Largest Number between "+a+" and "+b+" = "+larg(a,b));
    }
    static int larg(int a, int b)
    {
        return Math.max(a,b);
    }
}
