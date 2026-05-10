import java.util.Scanner;
public class perirhomb {
    public static void main(String[] args){
        Scanner in=new Scanner(System.in);
        System.out.println("Enter the side:");
        float s=in.nextFloat();
        in.close();
        System.out.printf("Perimeter of Rhombus: %.4f units",4*s);
}
}
