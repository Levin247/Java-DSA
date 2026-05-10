import java.util.Scanner;//Intermediate Java Prgms 
                         //Prgm No.10:Calculate CGPA Java Program
public class cgpa {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter the Number of subjects:");
        int n=in.nextInt();
        in.close();
        System.out.println("CGPA: "+Cg(n));
        
    }
    static float Cg(int n)
    {
        Scanner in=new Scanner(System.in);
        int sum=0,tc=0;
        System.out.println("Enter the Grade Point for each subject and the No.of Credits:");
        for(int i=0;i<=n;i++)
        {
           float gp=in.nextFloat();
           int cr=in.nextInt(); 
           tc+=cr;
           sum+=gp*cr;
        }
         in.close();
        return sum/tc;
    }
    
}
