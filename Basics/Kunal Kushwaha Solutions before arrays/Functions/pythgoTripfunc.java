import java.util.Scanner;
public class pythgoTripfunc {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter three numbers:");
        int a,b,c;
        a=in.nextInt();
        b=in.nextInt();
        c=in.nextInt();
        in.close();
        Pytha(a,b,c);

    }
    static void Pytha(int d,int e,int f)
    {
        if(d==e && e==f)
        System.out.println(d+","+e+","+f+" are not Pythagoras Triplets");
        else
        {
         int max=Math.max(d,Math.max(e,f));
         if(max==d)
         {
            if(e*e+f*f==d*d)
            System.out.println(d+","+e+","+f+" are Pythagoras Triplets");
            else
            System.out.println(d+","+e+","+f+" are not Pythagoras Triplets");
         }
         if(max==e)
         {
            if(f*f+d*d==e*e)
            System.out.println(d+","+e+","+f+" are Pythagoras Triplets");
            else
            System.out.println(d+","+e+","+f+" are not Pythagoras Triplets");
         }
         if(max==f)
         {
            if(d*d+e*e==f*f)
            System.out.println(d+","+e+","+f+" are Pythagoras Triplets");
            else
            System.out.println(d+","+e+","+f+" are not Pythagoras Triplets");
         }
    }
}
}
