import java.util.Scanner;//Prgm No.3:Write a program to input principal, time, and rate (P, T, R) from the 
                         //user and find Simple Interest.
public class SI {
  public static void main(String[] args) {
    Scanner in=new Scanner(System.in);
    System.out.println("Enter the principal,rate and time.");
    float p=in.nextFloat();
    float r=in.nextFloat();
    float t=in.nextFloat();
    in.close();
    System.out.println("Simple Interest: "+SimInt(p,r,t));
  }  
  static float SimInt(float p, float t, float r)
  {
    return p*r*t/100;
  }
}
