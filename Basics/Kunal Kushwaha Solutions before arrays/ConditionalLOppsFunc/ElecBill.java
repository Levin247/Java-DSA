import java.util.Scanner;// Itermediate Java Prgms
                         //Prgm No.2:Calculate Electricity Bill

public class ElecBill {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter the Previous Month Readings:");
        float unp=in.nextFloat();
        System.out.println("Enter the Current Month Readings:");
        float unc=in.nextFloat();
        in.close();
        if(Ele(unp,unc)==0)
        System.out.println("Invalid Input");
        else 
        System.out.println("Bill: "+Ele(unp,unc));
    }
    static float Ele(float unp, float unc)
    {
       
       float u=Math.abs(unc-unp);// See here I'm using Math.abs() as my Units consumed before and after can be 
                                    // less or more.
        if(u>=0 && u<=100)
        return 50f+((5f/100f)*u*4f)+u*4f;
        else if(u>100 && u<=200)
        return 50f+(5f/100f)*(4f*100+(u-100)*5.50f)+(4f*100+(u-100)*5.50f);
        else if(u>200)
        return 50f+(5f/100f)*(4f*100+5.50f*100+(u-200)*7f)+(4f*100+5.50f*100+(u-200)*7f);
        else 
        return 0;
    }

}
