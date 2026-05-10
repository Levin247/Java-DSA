import java.util.Scanner;
public class comInte {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter Principal:");
        double p=in.nextDouble();
        System.out.println("Enter Rate in Percentage:");
        double r=in.nextDouble();
        System.out.println("Enter Time:");
        double t=in.nextDouble();
        System.out.println("Enter No.of Times Interest is compunded per year:");
        int n=in.nextInt();// Will be an Integer.
        in.close();
        System.out.println("Compound Interest: "+Ci(p,r,t,n));
        
    }
    static double Ci(double p, double r, double t, int n)
    {
      if(p<0||r<0||t<0||n<=0)
      throw new IllegalArgumentException("Principal cannot be Negative.");// This is an advanced way to throw
      // an exception for serious or re-usabale validations.
      return p*Math.pow((1+(r/(100*n))),(n*t))-p;
    }
}