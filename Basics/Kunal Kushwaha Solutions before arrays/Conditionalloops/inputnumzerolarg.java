import java.util.Scanner;
public class inputnumzerolarg {
                                     /*Prgm No.25:Take integer inputs till the user enters 0 and print the largest number from all.*/
                                    
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("Keep entering numbers till you enter 0:");
        int max=0;               //   See max=0 cannot be considered as then if we enter -ve numbers then all the numbers(meaning -ve) 
                                 //   among that largest will be -ve. 0 should be considered as a stopping point and not like a number as such.
                                 //   It should somewhat be like entering x.
        while(true)
        {
            int num=in.nextInt();
            if(num==0)
            break;
            if(num>max)
            max=num;
        }
        in.close();
        System.out.println("Maximum: "+max);
    }
}
