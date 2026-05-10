import java.util.Scanner;
public class sumofnnum {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter the limit:");
        int n=in.nextInt();
        float sum=0.0f;
        System.out.println("Enter the numbers:");
        for(int i=1;i<=n;i++)
        {
            int num=in.nextInt();
            sum+=num;
        }     
        in.close();
        System.out.println("Average: "+Avg(n,sum));
    }
    static float Avg(int n,float sum)
    {
        return sum/n;
    }

}
