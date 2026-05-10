import java.util.Arrays;
public class Vaargs {
    public static void main(String[] args) {
        System.out.println("Welocme to Varargs Tutorial");
        System.out.println("Sum="+sum(4,5));
        //System.out.println("Sum="+sum(5,12,7));//Will show error as sum has only 2 integer parameters.
        System.out.println("Sum="+sum1(4,5,7));
        //System.out.println("Sum="+sum1(4,5,7,2));//Will show error as sum1 has only 3 integer parameters.
        /*So this will problem will be solved by varargs and we don't need to create multiple methods for adding 
        multiple numbers.*/

        System.out.println(sum2(34,43,33,33,33));
        System.out.println(sum2());//Ask how 0 comes here.
        System.out.println(sum2(339,454));


        //System.out.println(sum3());//Gives error.
        System.out.println(sum3(45,78,87,90,65,98));
        System.out.println(sum3(45,78));
    }
    static int sum(int a,int b)
    {
        return a+b;
    }
    static int sum1(int a,int b,int c)
    {
        return a+b+c;
    }

    static int sum2(int ...arr)
    {
        //arr behaves as an array.
        //So it's like int[] arr;
        int res=0;
        for(int i:arr)
        res+=i;

        return res;
    }


    static int sum3(int a,int ...ary)/*Here int a is compulsory to input.So we can't do how we did sum2 like:
    System.out.println(sum2()); So if for sum3 if I don't pass int a then it will show error.*/
    {
        int res=0;
        for(int i:ary)
        res+=i;

        System.out.println(Arrays.toString(ary));
        return res; 
    }
}
