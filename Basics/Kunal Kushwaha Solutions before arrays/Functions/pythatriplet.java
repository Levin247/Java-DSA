import java.util.Scanner;         //
public class pythatriplet {
    public static void main(String[] args) {
        
    Scanner in=new Scanner(System.in);
    System.out.println("Enter three numbers:");
    int a=in.nextInt();
    int b=in.nextInt();
    int c=in.nextInt();
    in.close();

    int max=Math.max(Math.max(a,b),c);
    if(max==a)
    {
        if(b*b+c*c==a*a)
        System.out.println(a+","+b+","+c+" are Pythgores Triplets ");
        else
        System.out.println("Not a Pythgores Theorem");
    }
    if(max==b)
    {
        if(a*a+c*c==b*b)
         System.out.println(a+","+b+","+c+" are Pythgores Triplets ");
         else
        System.out.println("Not a Pythgores Theorem");
    }
    if(max==c)
    {
        if(a*a+b*b==c*c)
         System.out.println(a+","+b+","+c+" are Pythgores Triplets ");
         else
        System.out.println("Not a Pythgores Theorem");
    }

}
}

