import java.util.ArrayList;
public class chummatwo {
    public static void main(String[] args) {

        int num=123;
        String str=num+"";
        ArrayList<Character> list=new ArrayList<>(str.length());
        for(char ch:str.toCharArray())
        list.add(ch);
        System.out.println(list);
    }
}
