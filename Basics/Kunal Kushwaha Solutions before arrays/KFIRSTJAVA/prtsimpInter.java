import java.util.Scanner;
public class prtsimpInter {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the principal,rate and time:");
        float pr=sc.nextFloat();
        float rt=sc.nextFloat();
        float t=sc.nextFloat();
        sc.close();
        float si=pr*rt*t/100;
        System.out.println("Simple Interest: "+si);

    }
    
}
