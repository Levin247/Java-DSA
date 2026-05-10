import java.util.Scanner;
public class revision_2 {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        //byte b=(byte)128;
       // System.out.println(b);
        //System.out.println("Enter three numbers:");
       // byte a=in.nextByte();
       // byte c=in.nextByte();
        //byte d=in.nextByte();
       // int m =a*c/d;/*When this expression is evaluated, all from a,c,d are promoted to int and then then expression is evaluated.*/
        //System.out.println(m);
        

       /*byte x=42;
        char c='a';
        short s=102;
        int i=50000;
        float f=5.76f;
        double d=.234;
        double res=(f*x)+(i/c)-(d-s);
        double res1=f*x+i/c-d-s;
        System.err.println(res);
        System.err.println(res1);*/


        String a="hello";
        String b=a;
        if(a==b)
        System.out.println("True");
    
        String c="hello";
        String d="hello";
        if(c==d)
        System.out.println("True");

        if(a.equals(c))
        System.out.println("True");
        else
        System.out.println("False");


        String m="Kunal";
        if(m.equals("Kunal"))
        System.out.println("True");
        else
        System.out.println("False");
        
        

        in.close();


    }
}
