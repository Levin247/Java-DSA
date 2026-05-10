import java.util.Scanner;//Intermediate Java Programs
                         //Prgm No.8:Calculate Depreciation of Value
public class Depriciation {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter the initial value of the assest:");
        float val=in.nextFloat();
        System.out.println("Enter the salvage value:");
        float sv=in.nextFloat();
        System.out.println("Enter the useful life in years:");
        float lf=in.nextFloat();
        System.out.println("Enter the number of years passed:");
        in.close();
        float yrs=in.nextFloat();// Here we use the Stright-Line Depriciation Method.
        System.out.println("Depreciated Value: "+Dep(val,sv,lf,yrs));
    }
    static float Dep( float val, float sv, float lf, float yrs)
    {
        return val-(((val-sv)/lf)*yrs);
    }
}
