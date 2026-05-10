class Solution {

    public static void main(String[] args) {
        System.out.println(countGoodSubstrings("xyzzaz"));
    }
    public static  int countGoodSubstrings(String s) {

        StringBuilder builder =new StringBuilder("");
        int k=3,n=s.length(),m=n-k;

        int count=0;
        for(int i=0;i<=m;i++)
        {
            boolean flag=false;
            for(int j=0;j<k;j++)
            {
                char ch=s.charAt(i+j);
                builder.append(ch);
            }
if((builder.charAt(0)!=builder.charAt(1)) && (builder.charAt(0)!=builder.charAt(2)) && (builder.charAt(1)!=builder.charAt(2)))
            {
                flag=true;
            }
            if(flag)
            count++;

            builder=new StringBuilder("");  
        }
        return count;
    }
}