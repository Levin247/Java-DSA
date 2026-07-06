import java.util.*;
public class Third
{
    public static void main(String[] args) 
    {
        ArrayList<Integer> list=new ArrayList<>();
        list.add(4);
        list.add(5);
        list.add(6);
        list.add(7);

        System.out.println(list);

        list.add(0,10);
        System.out.println(list);

    }
}