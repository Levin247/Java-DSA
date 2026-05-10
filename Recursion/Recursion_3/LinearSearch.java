
import java.util.ArrayList;

public class LinearSearch 
{
    
    public static void main(String[] args) 
    {

        int[] arr={2,3,1,4,4,5};

        /*Now example for the above array FindIndex finds for the element 4 from the start of the array
        and FindIndexfromLast finds the index from the end of the array so we have two 4's in our array 
        so we get answers as 3 and 4. So now if we want all the indices of the target element we store 
        them in an arraylist so instead of returning store them in an arraylist.*/

        //System.out.println(Find(arr,4,0));

        //System.out.println(FindIndex(arr, 4, 0));

        //System.out.println(FindIndexfromLast(arr, 4, arr.length-1));

        /*FindAllIndex(arr, 4, 0); 
        System.out.println(list);*/

    
        //System.out.println(FindAllIndex1(arr, 4, 0, new ArrayList<>()));


        System.out.println(FindAllIndex2(arr, 4, 0)); 
    }


    //For this recursion stops as soon as the match is found so it stops as when Find(arr,4,3) and doesn't proceed further with the other recursive steps further after that step. This explanantion is available in the optimal book notebook.
    static boolean Find(int[] arr,int target,int index)
    {
        if(index==arr.length)
        {
            return false;
        }

        return arr[index]==target || Find(arr, target, index+1);
    }



    //Returning Index
    static int  FindIndex(int[] arr,int target,int index)
    {
        if(index==arr.length)
            return -1;

        if(arr[index]==target)
            return index;

        return FindIndex(arr, target, index+1);
    }


    //Find Index from last
    static int  FindIndexfromLast(int[] arr,int target,int index)
    {
        if(index==-1)
            return -1;

        if(arr[index]==target)
            return index;

        return FindIndexfromLast(arr, target, index-1);
    }


    //Find all Indices of the target
    static ArrayList<Integer> list=new ArrayList<>();
    static void FindAllIndex(int[] arr,int target,int index)
    {
        if(index==arr.length)
            return;

        if(arr[index]==target)
            list.add(index);

        FindAllIndex(arr, target, index+1);
    }


    //FindAllIndex1
    //Adding ArrayList as Parameter and returning the ArrayList:
    static ArrayList<Integer> FindAllIndex1(int[] arr,int target,int index,ArrayList<Integer> list)
    //This parameterised arraylist is a reference to the original arraylist and it causes change to the original arraylist object.

    //Here we are adding in the same ArrayList object just via a different reference varible.
    {
        if(index==arr.length)
            return list;

        if(arr[index]==target)
            list.add(index);

        return FindAllIndex1(arr, target, index+1,list);
    }

 
    //FindAllIndex2 
    static ArrayList<Integer> FindAllIndex2(int[] arr,int target,int index)
    {
        ArrayList<Integer> list=new ArrayList<>();
        if(index==arr.length)
            return list;
        
        //This will contain answer for that function call only.
        if(arr[index]==target)
            list.add(index);

        ArrayList<Integer> ansFromBelowCalls=FindAllIndex2(arr, target, index+1);

        list.addAll(ansFromBelowCalls);

        return list;
    }
    
}

