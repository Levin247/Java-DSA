import java.util.Scanner;// Prgmo No.6:Input currency in rupees and output in USD.
public class RupUSD {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter Rupees:");
        float cur=in.nextFloat();
        in.close();
        System.out.printf(cur+" into USD = %.2f",CUR(cur));

    }
    static float CUR(float a)
    {
        return a/83.20f;
    }
}
