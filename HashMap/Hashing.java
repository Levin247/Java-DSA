//TO implement Hashmap we will have to import 
//java.util.HashMap
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class Hashing
{
    public static void main(String[] args) {
        //country(key),population(value)
       HashMap<String,Integer> map=new HashMap<>();


       //Insertion Operation
       map.put("India",120);
       map.put("USA",150);
       map.put("China",170);

       System.out.println(map);
       //The order of printing was different.
       //So we come to know that hashmaps are unordered maps.

       map.put("China",180);
       System.out.println(map);


       //Search:Using contains()
       if(map.containsKey("China"))
       {
        System.out.println("Key present in the map");
       }

       else
       {
        System.out.println("Key not present in the map");
       }



       //Get Function:To get the key value
       System.out.println(map.get("China"));
       System.out.println(map.get("Indonesia"));

       //Iteration in Hashmap
       for(Map.Entry<String,Integer> element:map.entrySet())
       {
        //element has my pair
        System.out.println(element.getKey());
        System.out.println(element.getValue());
       }

       Set<String> keys=map.keySet();
       for(String key:keys)
       {
        System.out.println(key+" "+map.get(key));
       }

       //TO remove a pair:I'll pass the key
       map.remove("China");
       System.out.println(map);
    } 
}