public class first{
    public static void main(String[] args) {
        //Q.store a roll number
//        int a=19;
        //Q.Store a person's name
//        String name="Levin Thomas";
        // Q. Now store 3 roll numbers
      /*int r1=23;
        int r2=67;
        int r3=43;*/
        // If it was for 500 roll numbers then doing this wouldn't make sense. This would be easier if there was a data structure called arrays for this.
        // An Array is a collection of data types, it can be primitives,ojects or even complex data types, basically whatever you wanna store, it can be in an array.

        //Syntax:
        /*  datatype[] variable_name= new datatype[size]; */
        

        // Q.Store 5 roll numbers
 //       int[] rnos=new int[5];
        // or Directly
 //       int[] rnos2={23,12,45,67,15};

        /*Point 1:
        1. The datatype of the array basically represents what type of data is stored in the array.
        We cannot do something like this:
        int[] rnos={23,56,"Levin",45}; This we cannot do as it should be of the same datatype, here Levin is String but 23,56,45 are integers which is not possible to store
        in an array.

        2. All the type of data in the array should be same. We cannot mix and match the datatypes in the array. It cannot be like 1st element:int,
        2nd element:float, 3rd element:String ,4th element:int again , 5th element:boolean. We cannot do this. If we are making a boolean array 
        it should contain elements of boolean only. If we making  an array of our own datatype it should be of that only.

        That datatype of the array is like: in String-
        String[] ar=new String[10];

        3.int[] rnos=new int[10]; This int bracket here means that the rnos reference variable is pointing towards an array object that conatins type integer elements*/
        //***********************************************END************************************ */



 //       int[] ros;// This is Know as declaration of an array.Here ros is getting defined in the stack.Here it is not pointing towards anything 
        // Here memory creation didn't happen 

 //       ros=new int[5];//This is the initialization. Actual memeory creation happens here.Here object is being created in the heap memory.

 /*    If we wanna declare and then initilaize we do this:
        int[] arr;
        arr=new int[5];Just the array name will be there here meaning arr here.
  */
       
    
       /*We need to mention the size if we aren't doing direct initilaization like: int[] rnos2={23,12,45,67,15};
       We need to mention the size like this:

       int[] rnos=new int[size]; If we don't mention the size an error will pop up.*/

       ////////////////////////////////////////////////////NOTEBOOK//////////////////////////////////////////////////////////////
       

      int[] ros;
      ros=new int[5];
      System.out.println(ros[1]); /*For these 3 lines of code. The output will be 0 as the array does not contain values. For an integer array by default
      all elemets are gonna be zero if there are no elments in the array.So basically  bcuzx there are no values in the array here and the size of the array is 5 
      so it's gonna be like 0 0 0 0 0. So all values will be 0 if the indices are not initialised by values nor  if they not given by the user.*/

      String[] arr=new String[4];
      System.out.println(arr[0]);/*For these 3 lines of code. The output is gonna be null as there are no elements in the array arr. null basically means 
      there is no datatype. it is like a special literal. You can cast/assign it to any particular reference type like shown in here in these 3 lines of code.
      Now you print any element from the array arr it is gonna show null itself as none of it is assigned to a variable.
      */
      /*We can't do this:
      null a= anything. We can't do it.
      But we can do this:
      String str=null;

      But this will give error :
      int num=null; 

      Therefore we cannot assign null to primitives but we can assign it to non-primitives only.String is non-primitive and int is primitive.
      Any reference variable by default is going to have the null type unless assigned to anything if it is non-primitive only.

      It is a special value that is a literal that is not an object nor datatype that by default reference varibales point to.*/



    }
   
}