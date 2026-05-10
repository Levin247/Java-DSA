import java.util.*;

class Solution 
{
    public static void main(String[] args) {
        int[] arr={1,2,3};
        System.out.println(subsets(arr));
    }
    public static List<List<Integer>> subsets(int[] arr) 
    {
         List<List<Integer>> outer=new ArrayList<>();
         int index=0;
         ArrayList<Integer> list=new ArrayList<>();
         return Subsets(outer,index,arr,list);
    }

    public static List<List<Integer>> Subsets(List<List<Integer>> outer,int index,int[] arr, ArrayList<Integer> list)
    {
      
        if(index==arr.length)
        {
            outer.add(list);
            System.out.println(outer);
            return outer;
        }
        
        //Pick 
        list.add(arr[index]);
        outer=Subsets(outer,index+1,arr,list);
       // System.out.println(list1);

        list.remove(list.size()-1);
        //Not Pick
        outer=Subsets(outer,index+1,arr,list);
        //System.out.println(list2);

        return outer;

        
    }
}