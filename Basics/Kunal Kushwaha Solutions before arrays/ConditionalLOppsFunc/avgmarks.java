import java.util.Scanner;//Intermediate Prgms
                         //Prgm No.12:Calculate Average Marks
public class avgmarks {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter the No.of Subjects:");
        int n=in.nextInt();
        float sum=0.0f;
        System.out.println("Enter the marks of each subject:");
        for(int i=1;i<=n;i++)
        {
        float s=in.nextFloat();
        sum+=s;
        }
        in.close();
        System.out.println("Average: "+Avg(n,sum));
    }
    static float Avg(int n,float sum)  
    {
     return sum/n;  
    // sc.close();// See unreachable code this is as return takes control out of the method.
}
}

