public class xyz {
    public static void main(String[] args)
    {
        int[] arr={1,2,0,0};
        int sum=0;
        for(int i:arr)
        sum=sum*10+i;          //Ask why sum*=10+i won't work properly.
        System.out.println(sum);
    }
}
