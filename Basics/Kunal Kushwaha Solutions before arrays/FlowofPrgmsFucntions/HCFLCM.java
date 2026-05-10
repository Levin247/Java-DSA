import java.util.Scanner;//Prgm No.4:Take 2 numbers as inputs and find their HCF and LCM.
public class HCFLCM {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter two Numbers:");
        int a=in.nextInt();
        int b=in.nextInt();
        in.close();
        System.out.println("LCM of "+a+" and "+b+" = "+LCM(a,b));
       // System.out.println("HCF of "+a+" and "+b+" = "+HCF(a,b));
    }
    /*static int HCF(int c, int d)
    {
        if (c==0 && d==0)
        return 0;
        else
        {
        int max=Math.abs(Math.max(c,d));
        int div=1;
        for(int i=1;i<=max;i++)// For Negative Numbers the problem here is that i as it is 1,2,3..
                                         // for example -18 and -48 so when the condition reaches i<-48 for example
                                        // it becomes false right so this loop is wrong.
        {
            if(c%i==0 && d%i==0)
            div=i;     // See if I give int div here the problem is that it is limited to the for loop block
                       // so it shows error when I'm returning div as return statement is outside for loop.                                           
        }
        return div;

    }
    }*/
    static int LCM(int c,int d)
    {
        if(c==0 && d==0)
        return 0;    
        else 
        {
            for(int i=1;i<=Math.abs(c*d);i++)
            {
                if(i%c==0 && i%d==0)
                return i;
            }

        }
        return 0;// See I added this bcuz as error was throwing up stating the method must always return an 
                // int value but as bcuz if the loop fails to find the LCM which is rare this at least returns a fallback.
                // It needs to return somehting if both the if and else aren't satisfied ig.
    }
}


    


