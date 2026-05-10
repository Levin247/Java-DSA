public class NumbersExampleRecursion 
{
    public static void main(String[] args) 
    {
        print(1);
    }
    
      /*If we see the NumbersExample Prgm it was just taking a number,printing a number and calling another function.
      
      So the point is if all these functions have the same body and are doing the same things then why are we creating multiple functions. */


      //So solution for this is to call the function itself.

      static void print(int n)
      {
        //This is the base condition:
        if(n==5)
        {
            System.out.println(n);
            return;
           //Very Important Note: //The function will return to where it was called: meaning it will return to print(n=4) function call.
        }

        System.out.println(n);
        print(n+1);//This is the recursive call. 
        /* As see in the NumbersExample Prgm if we see 
        print1(1) was calling print2(2), and print2(2) was calling print3(3) and so on....
        So in general print(n) was calling print(n+1). */

        /* Now when the value of n is 5 it is not calling anything. */

        /*In NumbersExample Prgm print5() had a different 
        body comapred to the other print() functions as it was not calling any other print() function. */

        /*So when n=5 we are not calling any function. */
      }


      /* If you are calling a function again and again you can treat it as a seperate call in the stack.*/

      //Notebook
}
