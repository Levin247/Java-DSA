import java.util.Scanner;
public class Largest {
    public static void main(String[] args) {
        Scanner in =new Scanner(System.in);
        System.out.println("Enter 3 numbers:");
        int a=in.nextInt();
        int b=in.nextInt();
        int c=in.nextInt();
        in.close();
     /*  int max=a;
        if(b>max)
        max=b;
        if(c>max)
        max=c;
        System.out.println("Maximum:"+max);*/

     /* int max=0;
        if(a>b)
        max=a;
        else
        max=b;
        if(c>max)
        max=c;*/

    //  int max=Math.max(a,b); then I can pass this again to Math.max() and call again
        int max=Math.max(c,Math.max(a,b));
        System.out.println("Maximum: "+max);

    }
    
}
