import java.util.*;
public class ArrayList2DBrocode {
    public static void main(String[] args) {
        
   //2d ArrayLists- It is a dynmaic lists of lists. 
   // You can change the size of these lists during runtime.


   ArrayList<ArrayList<String>> groceryList= new ArrayList<>();



   ArrayList<String> bakerylist=new ArrayList<>();
   bakerylist.add("Pasta");
   bakerylist.add("Garlic Bread");
   bakerylist.add("Donuts");
   System.out.println(bakerylist);

   System.out.println(bakerylist.get(0));



   ArrayList<String> produceList=new ArrayList<>();
   produceList.add("Tomatos");
   produceList.add("Zucchini");
   produceList.add("Peppers");



   ArrayList<String> drinksList=new ArrayList<>();
   drinksList.add("Sode");
   drinksList.add("Coffee");
   System.out.println(drinksList);



   groceryList.add(bakerylist);
   groceryList.add(produceList);
   groceryList.add(drinksList);


   System.out.println(groceryList);
   System.out.println(groceryList.get(0));
   System.out.println(groceryList.get(0).get(0));

   //Make this all to one List




}
}
