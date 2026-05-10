import java.util.Scanner;
public class CondLoop
{
    public static void main(String[] args)
    {
           int sal=25400;
           if(sal>10000)
           sal=sal+2000;
           else
           sal=sal+1000;
           System.out.println("Salary "+sal);
           for(int num=2;num<=10;num+=2)
           System.out.println(num);
           //print numbers from 2 to 10 specifically even numbers.
           Scanner input = new Scanner(System.in);
           System.out.println("Enter the value of n:");
           int n=input.nextInt();
           input.close();
           for(int i=1;i<=n;i++)
           System.out.println(i);

           // while loop
           /*Syntax:

           intialization;   if required
           while(condition)
           {
           body
            }*/
            int i=1;
            
                     while(i<=5)
            {
                System.out.println(i);
                i++;

            }

            //do while loop
            /*
            
            intialization; if required
            do
            {
            }while(condition);
            */

            int k=1;
            do{
                System.out.println(k);

            }while(k!=1);

    }
}