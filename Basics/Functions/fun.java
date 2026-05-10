import java.util.Scanner;
public class fun {
    public static void main(String[] args) 
    {
        //Take input of 2 numbers and print the sum
       /* Scanner in=new Scanner(System.in);
        System.out.println("Enter number 1:");
        int num1=in.nextInt();
        System.out.println("Enter number 2:");
        int num2=in.nextInt();
        in.close();
        int sum=num1+num2;
        System.out.println("Sum = "+sum);*/



        /*Method Defintion
         access modifier return_type method_name()
         { 
           body 
           return statement;
         }
         */
        //sum();   // This is how you call a function
       // sum();
    //  int ans=sum2();
       // System.out.println(ans);

        int awns=sum3(20,30);// In sum3(),20 should be passed as a and 30 as b, it should be in chronology.
        System.out.println(awns);
    }

    // return the value
    static int sum2()                    // not void as sum is to be returned and 
                                         //sum is integer so return_type is int
    {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter number 1:");
        int num1=in.nextInt();
        System.out.println("Enter number 2:");
        int num2=in.nextInt();
        in.close();
        int sum=num1+num2;
        return sum;             //return also means method ends and it makes the control go out of the method.
      //  System.out.println("Hi I'm Levin"); // This will not execute as return takes control out of method.
                                              // Java shows error also for this "Hi Levin..." statement as 
                                            //  it is unreachable.
    }      


        static void sum()
        {                    // error if method is not static as main() method is static
        Scanner in=new Scanner(System.in);
        System.out.println("Enter number 1:");
        int num1=in.nextInt();
        System.out.println("Enter number 2:");
        int num2=in.nextInt();
        in.close();
        int sum=num1+num2;
        System.out.println("Sum = "+sum);
        }


    /*return_type name(arguments) //when I dont wanna use Scanner again and again but pass the value when 
                                 // I call the method in main(), for that I use parameters.
     {
     body
     return statement
    }
    */


    static int sum3(int a, int b)
    {
        int sum=a+b;
        return sum;
    }
         
    
}

