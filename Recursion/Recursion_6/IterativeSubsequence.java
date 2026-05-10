import java.util.ArrayList;
import java.util.List;

public class IterativeSubsequence 
{
    public static void main(String[] args) 
    {
        int[] arr={1,2,3};

        List<List<Integer>> ans=subset(arr);

        for(List<Integer> list:ans)
        {
            System.out.println(list);
        }
        
    }

    static List<List<Integer>> subset(int[] arr)
    {
        //Creating a Double Dimensional ArrayList.
        List<List<Integer>> outer = new ArrayList<>();

        //Adding an Empty ArrayList to the Double Dimensional ArrayList(outer).
        outer.add(new ArrayList<>());

        for(int num:arr)
        {
            int n=outer.size();

            for(int i=0;i<n;i++)
            {
                //Ask doubt cause how intenral name can be used again and again.
                List<Integer> internal =new ArrayList<>(outer.get(i));
                internal.add(num);
                outer.add(internal);
                //After each iteration the variable internal is gone.
                /*
                every iteration creates a NEW object
                internal just temporarily points to it
                outer permanently stores it 
                  */

                //See this Program for OOP's.
            }

        }

        return outer;
    }
}
