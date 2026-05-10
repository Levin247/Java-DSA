import java.util.Scanner;// Intermediate Java Prgms
                         //Prgm No.4:Calculate Discount Of Product
public class Proddis {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter the Product's price and Discount Percentage");
        float pr=in.nextFloat();
        float dis=in.nextFloat();
        in.close();
        System.out.println("Discount price: "+dis(pr,dis));
    }
    static float dis(float pr,float dis)
    {
        return pr-dis/100*pr;
    }

}
