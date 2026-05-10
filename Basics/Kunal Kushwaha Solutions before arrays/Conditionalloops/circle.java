import java.util.Scanner;
public class circle {
    
    public static void main(String[] args)
    {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter the radius of the circle:");
        float r=in.nextFloat();
        in.close();
        float ar=(float)(Math.PI*Math.pow(r,2)); /* We can't put area(ar) as float as Math.PI=3.146767545345553 is double by deafult and 
                                         Math.pow() returns double but we still can do explicit conversion.Like 
                                         float ar=(float) Math.PI*Math.pow(r,2);But this what you just did here is wrong as see here only
                                         Math.PI is converted to float but Math.pow() returns double only so float*double gives ans in double 
                                         so do like this in which the final ans double*double gets converted to float:
                                         float ar=(float)(Math.PI*Math.pow(r,2));*/            
        System.out.println("Area of Circle: "+ar+" sq.units");
    }
}
