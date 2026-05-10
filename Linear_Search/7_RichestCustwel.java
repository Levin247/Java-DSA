public class 7_RichestCustwel {
    public static void main(String[] args) {
        System.out.println("Maximum: "+ans);
    }
    public int MaxWel(int[][] accounts)
    {
        int ans=Integer.MIN_VALUE;
        // person=row
        //account=col
        for(int[] ints:accounts)
        {
        // whenever you start a new coulmn,take a new sum for that row.
        for(int anInt: ints)
        /*****************************NOTEBOOK*******************************************/
        sum+=anInt;
        //Now we have sum of accounts of a person


        // Check with overall ans.
        if(sum>ans)
        ans=sum;
        }
        return ans;

}
