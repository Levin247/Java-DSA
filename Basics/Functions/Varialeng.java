import java.util.Arrays;
public class Varialeng {
    public static void main(String[] args) {
        fun(2,4,5,5,5,6,7,53,32,34);// I can pass any number of arguments.If I don't pass any argument also it
                                         // will work as it is an empty array then so 0 will get printed then.
        multiple(2,3,"Kunal","Levin","Albin");
        demo(2,3,4);
        demo("Kunal","Levin","Albin");
        // Now if I do 
        //demo(); This will give error as compiler cannot understand in compile time which demo() to take as 
        // there are no arguments of the specific type. This is called ambiguity.It cannot undrstand which one to run.
        // Therefore this cannot be empty.

    }
        
        static void fun(int...v){    // This internally is taken as an array of integers.Can be like(String..v)
                                     //(char.....v) .So this is variable length arguments.
                                     // Only 3 dots are allowed.
        System.out.println(Arrays.toString(v));

        }
    }
    // When printed and as it is stored as arrays.
    // Length is not constant and it is so called variable length arguments as arguments can vary.
    

    // WHAT IS i WANNA HAVE A MIX OF ARGUMENTS
    static void multiple(int a,int b,String...v){

    }
    // static void multiple(int a,int b, int.........v)

    // Also:
    // static void multiple(int a ,String...v,int c)- This is an error as variable argument parameter should be the last in the list.
    
static void demo(int...v)
{
       System.out.println(Arrays.toString(v));
}
static void demo(String...v)
{
       System.out.println(Arrays.toString(v));
}
}
