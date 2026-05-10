public class kunalmont { //Intermediate Java Prgm
 //Prgm No.25:Kunal is allowed to go out with his friends only on the even days of a given month. Write a program to
 // count the number of days he can go out in the month of August.
    public static void main(String[] args) {
        System.out.println("No.Days Kunal can go out: "+mon(31));
    }
    static int mon(int a)
    {
        int c=0;
        for(int i=1;i<=a;i++)
        if(i%2==0)
        ++c;
        return c;
    }
}
