import java.util.Scanner;
public class pericircle {
public static void main(String[] args) {
    
    {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter the radius of the circle:");
        float r=in.nextFloat();
        in.close();
      //  System.out.println("Perimeter of Circle: "+2*Math.PI*r+" units"); // We can use 
                                                                          //System.out.printf("Perimeter:%.2f units",ar); if area is stored
                                                                          // in aaras thn we get in 2 decimal places now if we we want 3 or 4
                                                                          //decinmal places we can write %.3f or %.4f, and f here denotes floating point 
                                                                          // numbers(i.e double and float) and not float.If you see carefully it is 
                                                                          // not S.O.Pln but System.ut.print();, here ln is not there.
                                                                        
     double ar=2*Math.PI*r;                                                                   
      System.out.printf("Perimeter:%.2f units",ar);                                                                    
}
}
}
