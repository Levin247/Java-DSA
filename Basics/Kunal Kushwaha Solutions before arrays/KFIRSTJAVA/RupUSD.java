import java.util.Scanner;
public class RupUSD
{
    public static void main(String[] args){
        Scanner jm=new Scanner(System.in);
        System.out.println("Enter the currency in Rupees:");
        float a=jm.nextFloat();
        jm.close();
        System.out.println("USD:"+(int)a/83.25);// see here prgm is correct but I tried to do explicit type conversion but it ain't happening.
    }
}