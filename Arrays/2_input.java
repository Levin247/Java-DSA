import java.util.Scanner;
import java.util.Arrays;
public class 2_input {
    public static void main(String[] args) { // Now  we know that here args is actually a String array.
        Scanner in=new Scanner(System.in);
        int[] arr=new int[5];    or // int[] arr={23,34,43,99,75};
        arr[0]=23;
        arr[1]=34;
        arr[2]=43;
        arr[3]=99;
        arr[4]=75; // Last index of arrays will always be size-1 as it starts from 0.
        // Internally it is stored as [23,34,43,99,75]
        // This thing here is that if the size of the array was 1000 then we can't do this. Then for that we use for loop.
        System.out.println(arr[3]);


        // Input using for loops
    /* for(int i=0;i<arr.length;i++)// Many times we might not know the size of the array so don't do i<5 but instead use arr.length
        {
            arr[i]=in.nextInt();
        }
        in.close();

        // Method 1 for printing:
        for(int i=0;i<arr.length;i++)// Printing the array
        {
            System.out.print(arr[i]+" ");
        }*/

        /*For Each Loop/Enhanced For Loop:
        
        Syntax:
        for(datatype varibale_name: array)
        {
           System.out.println(variable_name+" ");
        }*/



         // Method 2 for printing:
        for(int num:arr)// For every element in the array print the element.
        {
            System.out.print(num+" ");// Here num represents element of the array.
        }
       
     //   System.out.println(arr[5]); // See this one gives error as index is out of bounds as last index is index number 4 and as index 5 does not exist.
                                    // It shows indexoutofBounds error.

        
         // Method 3 for printing:
         System.out.println(Arrays.toString(arr));/*See here Arrays is a class and Arrays class has a toString() method and when we give an 
         array into it, it converts it into a String.The thing is that there are brackets and commas and all while printing like:[1,2,3,4,5] when
         I print using this Arrays.toString() method.
         So this is preferablly the best way to print.
          We need to import the Arrays class also here by typing :
         import java.util.Arrays;     */
        

    // Till this one here we delt with array of primitives like integer array.

    // Now we Deal with array of objects:
    
    String[] str=new String[4]; // Non-primitive types like Strings are considered arrays of objects.
    System.out.println("Enter some Strings upto 4:");
    for(int i=0;i<str.length();i++)
    str[i]=in.next();// If we enter : a b c d . Note here these are Strings and not characters.
    System.out.println(Arrays.toString(str)); 
    
     in.close();
     //********************* NOTEBOOKKKKKKKKKK************************************* */
     // We can try and modify the above array.
     str[1]="Levin";
     System.out.println(Arrays.toString(str));
     //******************************NOTEBOOK*************************************** */
    
    }
}
