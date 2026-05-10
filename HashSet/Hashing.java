//To create a Hashset we need to import Hashset
import java.util.HashSet;
import java.util.Iterator;
public class Hashing
{
    public static void main(String[] args) {
        //Creating a Hashset:
        HashSet<Integer> set=new HashSet<>();

        //Inserting elements:
        set.add(1);
        set.add(2);
        set.add(3);
        set.add(1);
        //Hashset only stores unique elements.

        //Searching:Use contains()

        if(set.contains(1))
        {
            System.out.println("Set contains 1");
        }

        if(!set.contains(6))
        {
            System.out.println("Does not contain ");
        }

        //Delete Function
        set.remove(1);
        if(!set.contains(1))
        {
            System.out.println("Does not contain 1");
        }

        System.out.println(set.size());

        System.out.println(set);

        //Iterator:
        //For that we need to do import java.util.Iterator
        Iterator it=set.iterator();
        //Functions of the iterator:hasNext,next functions

        while(it.hasNext())
        {
            System.out.println(it.next());
        }

    }
} 