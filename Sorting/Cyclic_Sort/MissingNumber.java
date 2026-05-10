public class MissingNumber {
    public static void main(String[] args) {
        int[] arr={3,0,1};
        System.out.println(missingnumber(arr));;
    }

static int missingnumber(int[] arr)
{
    int i=0;
    while(i<arr.length)
    {
        int correct=arr[i];
        //This arr[i]<arr.length is for example in the array [4,0,2,1] length is 4 and arr[0] is 4 so 4<4 no right so we ignore it.
        if(arr[i]<arr.length && arr[i]!=arr[correct])
        {
            swap(arr,i,correct);
        }
        else
        {
            i++;
        }
    }

    //Search for the first missing number
    for(int index=0;index<arr.length;index++)
    {
        if(arr[index]!=index)
        {
            return index;
        }
    }

    //Case 2:
    return arr.length;
}

static void swap(int[] arr,int first,int second)
{
     int temp=arr[first];
    arr[first]=arr[second];
    arr[second]=temp;
}
}

