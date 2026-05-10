import java.util.Scanner; // Intermediate Java Prgms 
                         //Prgm No.3:Calculate Average Of N Numbers
public class AvgnNNum
{
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter the limit:");
        int n=in.nextInt();
        in.close();
        System.out.println("Average: "+Avg(n));
    }
    static float Avg(int n)
    {
       if(n==0)
       return 0;
       int sum=0;
       for(int i=1;i<=n;i++)
       sum+=i;
       
       return (float)sum/n;
    }
}