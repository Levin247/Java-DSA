import java.util.Scanner;
public class inputnumtillzero {       /*Prgm no.24:Take integer inputs till the user enters 0 and print the sum of all numbers
                                       (HINT: while loop) */
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("Keep entering numbers till you enter 0:");
        int sum=0,num;
        while(true)
        {
           num=in.nextInt();
           if(num==0)
           break;
           sum+=num;
        }
        System.out.println("Sum = "+sum);
        in.close();
    }
}
