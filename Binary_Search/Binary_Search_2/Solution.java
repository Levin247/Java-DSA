import java.util.Arrays;

class Solution {

    public static void main(String[] args) {
        System.out.println(minimumSteps("11000111"));

    }
    static long minimumSteps(String s) {

        char[] arr=s.toCharArray();
        System.out.println(Arrays.toString(arr));
        int start=0;
        int end=start+1;
        int c=0;

        while(end<arr.length)
        {
            if(arr[start]=='1' && arr[end]=='0')
            {
                char temp=arr[start];
                arr[start]=arr[end];
                arr[end]=temp;
                c++;
            }
            start++;
            end++;
        }
        System.out.println(Arrays.toString(arr));
        return c;
    }
}