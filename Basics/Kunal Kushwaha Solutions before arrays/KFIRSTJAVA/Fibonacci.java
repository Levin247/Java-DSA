import java.util.Scanner;
public class Fibonacci {
    public static void main(String[] args) {
    Scanner hh=new Scanner(System.in);
    System.out.println("Enter a limit:");
    int n=hh.nextInt();
    hh.close();
    int a=0;
    int b=1;
    for(int i=2;i<=n;i++)         /*  We start from 2 as see if i=0, then what will be rpint for oth term, from 2 the summation starts right
                            like see i is equivalent to each number's index so 0 and 1 hold indices 0 and 1 and for 1(0+1) holds index 2 so
                             we start from 2.Now for example if you want to print the 0th position or 1st position it will not go inside the 
                            loop which is what we want and print 0 is n=0, and 1 is n=1 as conmdition in for loop becomes false as 2 is not 
                             less than or equal to n(if n is 0 or 1).*/
        
    {
        int temp=b;  
        b=a+b; 
        a=temp;             
    }
    System.out.println("Number at index "+n+"="+b);
}
}
