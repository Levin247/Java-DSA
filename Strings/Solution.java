class Solution {

    public static void main(String[] args) {
       System.out.println(decodeDNA(8,"00011011")); 
    }
    static String decodeDNA(int n, String s) {
        
        int start=0;
        int end=1;
        
        StringBuilder builder=new StringBuilder();
        
        while(end<n)
        {
           if(s.substring(start,end+1).contains("00"))   
           builder.append("A");
           else if(s.substring(start,end+1).contains("01"))
           builder.append("T");
           else if(s.substring(start,end+1).contains("10"))
           builder.append("C");
           else 
           builder.append("G");
           
           start+=2;
           end+=2;
        }
        return builder.toString();
        
    }
}
