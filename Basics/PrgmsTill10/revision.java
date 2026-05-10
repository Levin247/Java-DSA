import java.util.Scanner;
public class revision {
    public static void main(String[] args) {

        Scanner in=new Scanner(System.in);
        if(args.length>0)
        System.out.println(args[0]);
        //If no command line argument is given the program will throw an ArrayIndexOutOfBoundsException bcuz args[0] does not exist.
        else
        System.out.println("No command line argument provided");

        System.out.println("Hi"+in.nextInt());
        /* This is very interesting so if I enter 34 after "No command line arguments provided" then after that only will
           Hi34 be executed and it doesn't happen like Hi gets printed and then it waits for us to enter 34,no what happens is 
           in.nextInt is an input thing so that will happen first then only will System.out.println("H........") be executed.
           So input is taken first eg I enter 34 then Hi34 is printed. */
        //System.out.println();
      //  in.nextLine(); //This is to consume the newline character left by nextInt()
        System.out.println("Enter a String:"+in.nextLine());/*First input is taken as a String then Enter a String is printed along with the String we entered. Same way for the below ones.*/
        System.out.println("Enter a character:"+in.nextLine().charAt(0));
        in.nextLine();
        System.out.println("Enter a Floating Point Number:"+in.nextFloat());
        System.out.println("Enter a Double Value:"+in.nextDouble());

        float h=87.90374645454664664647674f;
        double d=87.90374645454664664647674;
        System.out.println(d);
        System.out.println(h);

        double m=in.nextDouble();//Here if I enter an integer value like 87 then implicit type conversion happens and it is stored in m as a double so output will be 87.0.
        System.out.println(m);
        int r=in.nextInt();
        System.out.println(r);


        int a=in.nextInt();
        int b=in.nextInt();
        int sum=a+b;
        System.out.println(sum);
        

        System.out.println("Enter a Number:");
        int k=(int)67.88f;
        System.out.println(k);
        

        System.out.println("Enter a Nummber:");
        byte y=(byte)128;
        System.out.println(y);
        in.close();
    }
}
