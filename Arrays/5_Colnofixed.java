import java.util.Scanner;
import java.util.ArrayList;
public class Colnofixed { // Here we will check why the column isn't of a fixed size like how he told like for eg in 
                          // int[][] the first bracket of the rows should be filled but not necessary for the column.That's why ColnoFixed
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
       /* int[][] arr={
                    {1,2,3,4},
                    {5,6},
                    {7,8,9}
                    };
    
    for(int row=0;row<arr.length;row++){
    for(int col=0;col<arr[row].length;col++)//The col here will keep changing based on the row size. So first at row of index 0, the arr[row].length
                                            //will be 4. So col<4 . The second time meaning for the row at index 1 arr[row].length will be 2
                                            // so col<2 . Then third time col<3.
    System.out.print(arr[row][col]+" ");
    System.out.println();


     /*int[] arr=new int[5];
        arr[0]=23;
        arr[1]=34;
        arr[2]=43;
        arr[3]=99;
        arr[4]=75;*/ // See arrays are of a fixed size here.But what if we don't know the size we need. So we want Java to handle the size for me 
        // and let me input any number of elements I want to. If we want this then we can use: ArrayList. It is similar to vectors in C++.
        // ArrayList is in the java.util package.

    /*Syntax of ArrayList:
    ArrayList<datatype> variable_name=new ArrayList<datatype>();           So here I will be creating ArrayList of that particular datatype here.
                                                                           So here I'm creating an object of ArrayList of that particular datatype.
                          OR
    ArrayList<datatype> variable_name=new ArrayList<>();                 It is not mandatory to type datatype in <> in =new ArrayList<>(); . But it isn't 
                                                                         a good practise. ArraysList is a class as it starts with a capital letter.
                                                                         ArrayList is slower than the standard array.*/
    
  // ArrayList<Integer> list=new ArrayList<>(10);// Basically we are saying here the type of data we can store in the list object. Here it is Integer.
    /*Eg: ArrayList<String> list=new ArrayList<>(10); But thing is that can do like this also:
     ArrayList<> list=new ArrayList<>(10); Here we didn't give any datatype which works but isn't a good practise.We can also do like:
     ArrayList  list=new ArrayList(10); which is also not a good practise.
     In <> we cannot pass the primitives like int,float etc but it should be Wrapper Classes that we pass. We cannot do like:
     ArrayList<int>=new ArrayList<int>(10); which is wrong(X) .


    ArrayList<Integer> list=new ArrayList<>(10); Here an object is being created of type ArrayList and list here is a reference variable 
    pointing to the object.*/
    ArrayList<Integer> list=new ArrayList<>(10);
  /*list.add(67); // The list object has a method called add();
    list.add(78);
    list.add(99);// We can create Wrapper classes as primitves as Objects.
    list.add(54);
    list.add(32);
    list.add(03);
    list.add(67);
    list.add(78);
    list.add(99);
    list.add(78);
    list.add(99);
    list.add(54);
    list.add(03);// Even tho initial size is mentioned which is 10 it doesn not matter as here there are more than 10 elements in the list. See even if size is 
    // not mentioned it doesn't matter as it is upto us on how many values to pass.*/

    //The initial capacity basically does not matter.

 /* System.out.println(list.contains(67));// Here we check whether list contains 67. It prints true as output as the list contains 67.
    System.out.println(list.contains(900));   Returns boolean
    System.out.println(list);
    list.set(0,99); // Here we are setting 0th index or updating it to 99.
    list.remove(2);// We are removing element at index 2 here.
    System.out.println(list);// We can directly print list. More in OOPs. Every class inherits the Object class.*/


    // input
    for(int i=0;i<5;i++)
    list.add(in.nextInt()); //So this is how we add elements to a list.

   //print:
   /* System.out.println(list);*/

   // Get item at any index: We cant't do list[index] to get an item, this is wrong. We need to do:
    for(int i=0;i<5;i++)
    System.out.println(list.get(i));
    in.close();
    /***************************************NOTEBOOK********************************************* */
   
       
       
    

    }
    }

