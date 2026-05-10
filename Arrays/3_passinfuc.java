import java.util.Arrays;
import java.util.Scanner;
public class 3_passinfuc 
{
    public static void main(String[] args) {
        int[] nums={3,4,5,12};
        change(nums);
        System.out.println(Arrays.toString(nums));
        Ar();
    }
    static void change(int[] arr)// Here we didn't have to print anything, as it is not necessary to print if the method is void. Here we are just calling the method 
                                // and in the method we just change the first element of the array.
    {
        arr[0]=99;
    }
    /**************************************NOTEBOOK************************************* */


    // Now let's learn about 2D-arrays in Java which we can imagine as a matrix. It is a multi-dimesnional array.2-D arrays:  3 4 5
    //                                                                                                                       4 7 9
    //                                                                                                                       9 8 6
    //For 1D-array we had one bracket but for 2D array we will have 2 brackets.
    /*Syntax:

    int[][] arr=new  int[3][];
    The 1st bracket is for no.of Rows and the 2nd bracket is for no.of Columns.
    Very Important: Specifying the no.of rows is mandatory but specifiying the columns isn't mandatory, meaning we can sepcify no.of columns or not specify.
    int[][] arr=new int[3][4];

    If we wanna do direct intialization then:
    int[][] arr={{1,2,3},{4,5,6},{7,8,9}};            or int[][] arr={
                                                                     {1,2,3},
                                                                     {4,5,6},
                                                                     {7,8,9}
                                                                      };
******************************NOTEBOOK**********************************************************

*/






/*int[][] arre={         //See here individual size of arrays at 0th index,1st index ,2nd index are varying and they are different objects 
             {1,2,3},// this is 0th index: arre[0]={1,2,3}  Eg-arre[0][2] is 3
             {4,5},// this is 1st index: arre[1]={4,5}  Eg-arre[1][1] is 5
             {6,7,8,9}// this is 2nd index: arre[2]={6,7,8,9} Eg- arre[2][0] is 6
             };*/




/* Inputing into an array:
We will run a for loop for every index: Like 0th index array , 1st index array , 2nd index array like that is how it works
Now we will take:*/

/*int[][] arrr=new int[3][2];
System.out.println(arrr.length);// This will give me no.of rows only as if we check the outside array it will contain only 3 elements as rows.Check 
// notebbok. For in the outer for loop you want it to run for every row like    [_,_,_,_,_,_]  0th index
//                                                                              [_,_,]         1st index
//                                                                              [_,_,_,_]      2nd index
// So the outer for loop will be for the rows.And the no.of rows will be till arrayname.length that is here as arrr.length. arrr.length gives 
// us the no.of rows basically which is no.of inner arrays. Again it should be less than arr.length as then from the above 0th index,1stindex,2nd index
// The length of the outside array will be 3.

for(int row=0;row<arr.length;row++)
{
    // for each column in every row I wanna take the input.
    for(int col=0;col<arrr[row].length;col++)// See columns will vary right or it can be the same but we will run the columns for each array of that
                                             // particular row right.
    arr[row][col]=in.nextInt();
    //**********************************************Notebook***********************************************/
    
   static void Ar()
   {
    Scanner in=new Scanner(System.in);
    System.out.println("Enter the array elements:");
    int[][] arrr=new int[3][3]; //int[3][2];
    System.out.println(arrr.length); 

    // This is how we input:
    for(int row=0;row<arrr.length;row++)
    for(int col=0;col<arrr[row].length;col++)
    arrr[row][col]=in.nextInt();

    // This is how we print:
    for(int row=0;row<arrr.length;row++)
    {
    for(int col=0;col<arrr[row].length;col++)
    System.out.print(arrr[row][col]+" ");
    System.out.println();// After printing every single row we are printing a new line to make it look like a matrix.
    }
    /* When I inputed 1 2 3 4 5 6 7 8 9 here I got output as 1 2 3 4 5 6 only as 3*2 is size of array so 3*2=6, So only those many elments can be 
    inputed , so make it's size as 3x3 to make it take 3*3= 9 elements.
    1 2 3 4 5 6 7 8 9 
    1 2 3 4 5 6             */


    // Now for printing we are gonna use Arrays.toString() and enhannced for loop:

    for(int row=0;row<arrr.length;row++)
    System.out.println(Arrays.toString(arrr[row])); 
    System.out.println();// See arrr of 0, arrr of 1, arrr of 2 are arrays itself.So row variable indicates the index of the 
    // inner array. See each element of the outside array is an array itself. So we get output as:
    /*[1, 2, 3]
      [4, 5, 6]
      [7, 8, 9] */

      /* Now replacing this with an enhanced for loop:
       Now enhanced for loop syntax:

        for(datatype varibale_name: array)
        {
           System.out.println(variable_name+" ");
        }
        
        for(int num:arr)
        {
            System.out.print(num+" ");
        }


        See now here w.k.t outer array has inner arrays.Now thing is that I wanna iterate over this outside array. In the arrr array every element
        itself is an array. See if we see the eg of enhanced for loop, this line to be precise:  for(int num:arr) , int here means in the arr
        array what is the type of data of every element. For the eg's case  it is an integer but but for our arrr array it is an array itself.

        So:

       */
       // This enhanced for each loop is for: 2D Arrays
       for(int[] a:arrr)// a is a representastion of every array in arrr
      {
        System.out.println(Arrays.toString(a));
      }



      // Eg of enhanced for loop with String:

      String[] h=new String[4];
       System.out.println(h[0]);
    //   Syntax:



       // This is for 1D String array. Same syntax as for any 1D Array.
      /* for(String elememt:array)     // This for each loop for String just ask chatGPT.
       System.out.println(element); T

       // For 2D Arrays it is like in String as:
       in chumma java Prgm:

       
       String[][] s={
                    {"Rohith","Kunal","Levin"},
                    {"Albin","Gautam","Keman"}
                    };
        for(String[] str:s)
        {
            System.out.println(Arrays.toString(str));
        }
      

   in.close();
}




}
