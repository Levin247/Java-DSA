import java.util.*;

public class IterativeSubsequenceNoDuplicate 
{
    public static void main(String[] args) 
    {
        int[] arr={1,2,2,1};

        List<List<Integer>> ans=subsetDuplicate(arr);

        for(List<Integer> list:ans)
        {
            System.out.println(list);
        }

    }


    static List<List<Integer>> subsetDuplicate(int[] arr)
    {
        //We do Arrays.sort(arr) so that the duplicate elements will be together.
        Arrays.sort(arr); 
        //Do one without Arrays.sort()
        List<List<Integer>> outer = new ArrayList<>();


        outer.add(new ArrayList<>());


        int start=0;
        int end=0;

        for(int i=0;i<arr.length;i++)
        {
            start=0;
            
            //if current and prevoius element is same, start=end+1.
            if(i>0 && arr[i]==arr[i-1])
            //i>0 as if i=0 then arr[0] and arr[0-1]=arr[-1] which is not exisiting.
            {
                start=end+1;
            }

            end=outer.size()-1;
            int n=outer.size();

            for(int j=start;j<n;j++)
            {
                List<Integer> internal =new ArrayList<>(outer.get(j));
                internal.add(arr[i]);
                outer.add(internal);
            }

        }
        return outer;
    }
}
