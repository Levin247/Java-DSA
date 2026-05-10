import java.util.ArrayList;
public class 4_ApnaArrList {
    public static void main(String[] args) {
        /*We already told that there are no primitves of ArrayList. So I can't create an ArrayList of int,float,double,char,boolean etc. but I
         can create an ArrayList of Integer class,Double class,Float class,Boolean class meaning I can use classes of primitve datatypes but not the datatype directly.                                          
         String is non-primitve so we don't need a class of it as it's not primitive.

         Syntax:
         ArrayList<Wrapper class for primitives only or non-primitives> variable_name=new ArrayList<Wrapper class for primitives/non-primitives>();

         OR

          ArrayList<Wrapper class for primitives/non-primitives> variable_name=new ArrayList<>();                             
          
          ArrayList<Integer> list=new ArrayList<Integer>();
          list here is a reference variable pointing to the object in memory.  Let's look at an example:*/

          ArrayList<Integer> list=new ArrayList<Integer>();

          //ArrayList<String> list2=new ArrayList<>();
          //ArrayList<Boolean> list3=new ArrayList<Boolean>();




          // ADDING ELEMENTS INTO THE LIST:                   .add()                           method
          list.add(0);
          list.add(2);
          list.add(3);
          System.out.println(list);


          //GETTING ELEMENTS FROM THE LIST:                   .get(index)                           method
          int a=list.get(0);
          System.out.println(a);



          //ADDING ELEMENTS IN BETWEEN:                        .add(index,element to add)      method
          list.add(1,1);
          System.out.println(list);



          //SET ELEMENT, MEANING CHANGING AN ELEMENT AT A PARTICULAR INDEX:   .set(index,element to change into)  method
          list.set(0,5);
          System.out.println(list);



          //DELETING ELEMENT:                                   .remove(index)                 method
          // I'm removing element at that particular index

          list.remove(3);
          System.out.println(list);




          //LIST CONTAINS AN ELEMENT:                            .contains(element)
          list.contains(67); // Returns a boolean value.

          //COUNTING ELEMENTS IN THE ARRAYLISt:                  .size()                       method
          // Basically we are getting the size of the ArrayList

          int sz=list.size();
          System.out.println(sz);
          
          //ITERATING IN ARRAYLIST:
          for(int i=0;i<list.size();i++)
          {
          System.out.print(list.get(i)+" ");
          }
          System.out.println();
        }
}
