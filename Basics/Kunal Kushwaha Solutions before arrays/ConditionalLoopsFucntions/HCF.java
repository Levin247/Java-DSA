import java.util.Scanner;// Intermediate Java Prgm
                         // Prgm No.19:HCF Of Two Numbers Program
public class HCF
{
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter two Numbers:");
        int a=in.nextInt();
        int b=in.nextInt();
        in.close();
        if(a==0 && b==0)
        {
            System.out.println("Invalid Entry");
            System.exit(0);// instead of the this just type : return;
        }
        System.out.println("HCF of "+a+" and"+" b : "+hcf(Math.abs(a),Math.abs(b)));
    }
    static int hcf(int a,int b)
    {
        //a=Math.abs(a);// I didn't make the numbers positive in the main() method bcuz then it would make a and b positive even when I would have to print them. 
        //b=Math.abs(b); ACtually we don't need to make it absolute here while we can do it when passing the values itself.
        for(int i=Math.max(a,b);i>=1;i--) // Math.max() as for numbers inut of 10 and 0 i should start from 10.
        // See I didn't put Math.abs(Math.max(a,b)); as then for inputs like -80 and 30 it would take max as 30 and just run till there.So it would be a problem.
        // So that's why I made them +ve in this method itself using Math.abs() which gives me absolute value.
        {
            if(a%i==0 && b%i==0)
            return i;
        }
        return 0;
    }
}
// math.lang package is imported by default in your java prgm and math.abs(); is present there.