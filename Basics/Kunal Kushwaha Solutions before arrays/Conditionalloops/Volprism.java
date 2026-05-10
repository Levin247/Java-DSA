/*import java.util.Scanner;
public class Volprism {
    public static void main(String[] args)
    {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter the Prism height:");
        float hh=in.nextFloat();
        System.out.println("The base options are:");
        System.out.println("1.Triangular");                   
        System.out.println("2.Rectangular");
        System.out.println("3.Square");
        System.out.println("4.Pentagonal");
        System.out.println("5.Hexagonal");
        System.out.println("Enter your choice:");
        int a=in.nextInt();
        switch(a)
        {
            case 1:
            {
            System.out.println("Enter the base length and height of the triangle");
            float b=in.nextFloat();
            float h=in.nextFloat();
            System.out.printf("Volume of Triangular Prism: %.2f cubic units\n",1.0/2*b*h*hh);
            break;
            }
            case 2:
            {
                System.out.println("Enter the length and breadth of the rectangle:");
                float l=in.nextFloat();                         //float l=in.nextInt(); works because of implicit conversion that takes
                float b=in.nextFloat();                         //float b=in.nextInt(); place automatically.
                System.out.printf("Volume of Rectangular Prism: %.2f cubic units\n",l*b*hh);
                break;
            }
            case 3:
            {
               System.out.println("Enter the side of the square:");
               float s=in.nextFloat();
               System.out.printf("Volume of Square Prism: %.2f cubic units\n",s*s*hh);
               break;
            }
            case 4:
            {
                System.out.println("Enter the side of the pentagon:");
                float s=in.nextFloat();
                System.out.printf("Volume of Pentagonal Prism: %.2f cubic units\n",1.0/4*(Math.sqrt(5*(5+(2*Math.sqrt(5)))))*Math.pow(s,2)*hh);
                break;
            }
            case 5:
            {
               System.out.println("Enter the side of hexagon:");
               float s=in.nextFloat();
               System.out.printf("Volume of Hexagonal Prism: %.2f cubic units\n", 3*Math.sqrt(3)/2*Math.pow(s,2)*hh);
               break;
            }
            default:
            System.out.println("Invalid Input");
        }
        in.close();/*  By default, System.out.printf(...)  and System.out.print() does not move to a new line at the end. 
                     So your output will stay on the same line as the next prompt or result, making it look messy so use \n to move to 
                     the next line but System.out.println() does move to the next line.*/


  //  }
//}


// Now see I can add a while loop if i want to run the program till case 5 and the break it from there.
 
import java.util.Scanner;// Write the same prgm with enhanced switch.
public class Volprism {
    public static void main(String[] args)
    {
        Scanner in=new Scanner(System.in);
        boolean k=true;

        while(k)      
                                            /*Great question! You're right in thinking that 1 represents true in some languages (like C or C++),
                                             but in Java, it's different:
                                            Java Doesn't Allow int in while(condition) In Java, the while loop condition must be a boolean, 
                                            not an int.So, this is not valid in Java:
                                            while(1) { ... }   // ❌ Compilation error*/
                                        
        {
        System.out.println("The base options are:"); // We can use same variables for different switch cases.
        System.out.println("1.Triangular");                   
        System.out.println("2.Rectangular");
        System.out.println("3.Square");
        System.out.println("4.Pentagonal");
        System.out.println("5.Hexagonal");
        System.out.println("6.Exit");
        System.out.println("Enter your choice:");
        int a=in.nextInt();
        switch(a)
        {
            case 1:
            {
            System.out.println("Enter the Prism height:");
            float hh=in.nextFloat();
            System.out.println("Enter the base length and height of the triangle");
            float b=in.nextFloat();
            float h=in.nextFloat();
            System.out.printf("Volume of Triangular Prism: %.2f cubic units\n",1.0/2*b*h*hh);
            break;
            }
            case 2:
            {
                System.out.println("Enter the Prism height:");
                float hh=in.nextFloat();
                System.out.println("Enter the length and breadth of the rectangle:");
                float l=in.nextFloat();                         
                float b=in.nextFloat();                         
                System.out.printf("Volume of Rectangular Prism: %.2f cubic units\n",l*b*hh);
                break;
            }
            case 3:
            {
                System.out.println("Enter the Prism height:");
                float hh=in.nextFloat();
               System.out.println("Enter the side of the square:");
               float s=in.nextFloat();
               System.out.printf("Volume of Square Prism: %.2f cubic units\n",s*s*hh);
               break;
            }
            case 4:
            {
                System.out.println("Enter the Prism height:");
                float hh=in.nextFloat();
                System.out.println("Enter the side of the pentagon:");
                float s=in.nextFloat();
                System.out.printf("Volume of Pentagonal Prism: %.2f cubic units\n",1.0/4*(Math.sqrt(5*(5+(2*Math.sqrt(5)))))*Math.pow(s,2)*hh);
                break;
            }
            case 5:
            {
               System.out.println("Enter the Prism height:");
               float hh=in.nextFloat();
               System.out.println("Enter the side of hexagon:");
               float s=in.nextFloat();
               System.out.printf("Volume of Hexagonal Prism: %.2f cubic units\n", 3*Math.sqrt(3)/2*Math.pow(s,2)*hh);
               break;
            }
            case 6:
            {
            System.out.println("Exiting Program");
            k=false;
            break;
            }
            default:
            System.out.println("Invalid Input");
        }
    }
    in.close();


    }
}

            

        
    

