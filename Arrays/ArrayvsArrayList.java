import java.util.ArrayList;
import java.util.Arrays;

public class ArrayvsArrayList {
    public static void main(String[] args) {
        String[] friends = new String[4]; // Fixed size.Size never changes once created.
        String[] friendsArray2 = {"John", "Chris", "Erik", "Luke"};

        ArrayList<String> friendsArrayList = new ArrayList<>();// Array Lists do not have a fixed size,it dynamically grows and shrink s. 
        ArrayList<String> friendArrayList2 = new ArrayList<>(Arrays.asList("John", "Chris", "Erik", "Luke"));

        System.out.println(friendsArray2[1]); // "Chris"
        System.out.println(friendArrayList2.get(1)); // "Chris"
        System.out.println();
    }
}



/*Arrays are of a fixed size 
        it can neither grow or shrink.*/

       

        // ArrayLists do  not have a fixed size.

        /*Arrays have a fixed size while ArrayList has Dynamic Sizing. */
