import java.util.Scanner;

public class Scoping {
    public static void main(String[] args) {
        int a=10;    // int a and int b here is in the scope of main method().So it is available to everything of main method.
        // like a and b will be available to everything within the purple curly braces{} meaning that purple block.
        int b=20;
        String name="Levin";
       // System.out.println(num);// num cannot be accessed here as it's scope is limited to random().
        //System.out.println(marks); marks scope is limited to random() so if we try to print here it shows us an error.
        {                 // this is a block code.This is an inner block of the outer (purple) block.
          // int a=78;        // We are intializing the the same reference variable again which gives us an error. 
             a=100;           // We re-assisgned the original reference variable to another value.
            int c=99;    // instead we can do  a=78;As a is already initialized outside the block.
            name="Rahul";
            System.out.println(name);

                          
        }
       // System.out.println(c);// Error as c is in the scope of the blue block.Values initialized in a block will 
                              // remian in the block. They cannot be used outside the block.
        System.out.println(name);
       
    }
    static void random(int marks)
    {
      //  System.out.println(a);// a can only be accessed in main() method only as it's cope is limited to main method.
        int num=67;
        System.out.println(marks);
    }
    // The above part is called function scope.

    static void swap(int n1,int n2)
    {
        int temp=n1;
        n1=n2;
        n2=temp;
        // This change will only be valid in this function scope only.
    }
    /*You're spot on, Levin — that swap(int n1, int n2) method demonstrates pass-by-value in Java. Even though the values are swapped inside the method, the change doesn't affect the original variables in main().
Here’s a complete program to illustrate that behavior:
class Demo {
    static void swap(int n1, int n2) {
        int temp = n1;
        n1 = n2;
        n2 = temp;
        System.out.println("Inside swap(): n1 = " + n1 + ", n2 = " + n2);
    }

    public static void main(String[] args) {
        int a = 5;
        int b = 10;
        System.out.println("Before swap(): a = " + a + ", b = " + b);
        swap(a, b);
        System.out.println("After swap(): a = " + a + ", b = " + b);
    }
}


🧠 Output:
Before swap(): a = 5, b = 10
Inside swap(): n1 = 10, n2 = 5
After swap(): a = 5, b = 10


🔍 Why This Happens
Java passes primitive types by value, meaning:
- n1 and n2 are copies of a and b
- Swapping them doesn’t affect the original
 */



 /*Alright Levin, let’s make the swap actually happen — by using references instead of primitive values. Since Java is pass-by-value even for objects, we need to pass a reference to a mutable object like an array or a wrapper class.
Here are two clean ways to do it:

✅ Method 1: Swap Using an Array
class Demo {
    static void swap(int[] arr) {
        int temp = arr[0];
        arr[0] = arr[1];
        arr[1] = temp;
    }

    public static void main(String[] args) {
        int[] nums = {5, 10};
        System.out.println("Before swap: " + nums[0] + ", " + nums[1]);
        swap(nums);
        System.out.println("After swap: " + nums[0] + ", " + nums[1]);
    }
}


🔍 Why It Works
- Arrays are objects in Java.
- When you pass nums, you're passing a reference to the array.
- So changes inside swap() affect the original array.


 */


    //Scoping in for loops
    for(int i=1;i<4;i++)// i can't be accessed outside for loop
    {
    System.out.println(i);
    int u=99;            // Values defined in the scope of the for loop can't be intialised again.
                        // Now u can't be used outside as it's out of scope.
    }

/*(Anything intialised outside the block can be used inside the block but cannot be re-intialised inside
 the block ). Anything intilaised inside the block cannot be used outside the block but can be initiliased
  outside the block.

  Eg- staic void keman()    // This is what the seocnd statement from the above paragraph means.
  {
    int c=99;
  }
    int c=99;          // This block is correct.Bascially I'm re=initializing c here.


    // int a=10;-> This initialising,basically creating a new reference variable.
    a=99; -> Updating */
    
}



