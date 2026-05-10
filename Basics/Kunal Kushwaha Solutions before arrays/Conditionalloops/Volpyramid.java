import java.util.Scanner;
public class Volpyramid {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        boolean check=true;

        while(check)
        {
            System.out.println("Base options are:");
            System.out.println("1.Triangle");
            System.out.println("2.Square"); 
            System.out.println("3.Rectangle"); 
            System.out.println("4.Pentagon");
            System.out.println("5.Hexagon"); 
            System.out.println("6.Octagon");
            System.out.println("7.Exit");
            System.out.println("Enter your choice:");
            int a =in.nextInt();
            switch(a)
            {
                case 1->         // Enhanced switch
                {
                    System.out.println("Enter the height of the pyramid:");
                    float hh=in.nextFloat();
                    System.out.println("Enter the base and height of the triangle:");
                    float b=in.nextFloat();
                    float h=in.nextFloat();
                    double vol=(1.0/3)*(1.0/2*b*h)*hh;
                    System.out.printf("Volume of Tetrahedron: %.3f cubic units\n",vol);
                    System.out.println();             // To visually look goodas as \n puts you in next line but S.O.Pln() gives a space.
                }
                case 2->
                {
                    System.out.println("Enter the height of the pyramid:");
                    float hh=in.nextFloat();
                    System.out.println("Enter the base length of sqaure:");
                    float b=in.nextFloat();
                    System.out.printf("Volume of Sqaure Pyramid: %.3f cubic units\n",1.0/3*Math.pow(b,2)*hh);
                    System.out.println();       
                }
                case 3->
                {
                    System.out.println("Enter the height of the pyramid:");
                    float hh=in.nextFloat();
                    System.out.println("Enter the length and breadth of the rectangle:");
                    float l=in.nextFloat();
                    float b=in.nextFloat();   
                    System.out.printf("Volume of Rectangular Pyramid: %.3f cubic units\n",1.0/3*l*b*hh);
                    System.out.println();
                }
                case 4->
                {
                    System.out.println("Enter the height of the pyramid:");
                    float hh=in.nextFloat();
                    System.out.println("Enter the apothem and the length of a side of pentagon:");
                    float ap=in.nextFloat();
                    float s=in.nextFloat();
                    System.out.printf("Volume of Pentagonal Pyramid: %.3f cubic units\n",1.0/3*1.0/2*5*s*ap*hh);
                    System.out.println();
                }// Base area=1.0/2*5*s*ap , so here 5*s gives perimeter as base area=1.0/2*perimeter*apothem
                case 5->
                {  
                    System.out.println("Enter the height of the pyramid:");
                    float hh=in.nextFloat();
                    System.out.println("Enter the side length of a hexagon:");
                    float s=in.nextFloat();
                    System.out.printf("Volume of Hexagonal Pyramid: %.3f cubic units\n",1.0/3*(3*Math.sqrt(3)/2*Math.pow(s,2))*hh);
                    System.out.println();
                }

                case 6->
                {
                    System.out.println("Enter the height of the pyramid:");
                    float hh=in.nextFloat();
                    System.out.println("Enter the side and the apothem of the octagon:");
                    float s=in.nextFloat();
                    float ap=in.nextFloat();
                    System.out.printf("Volume of Octagonal Pyramid: %.3f cubic units\n",1.0/3*1.0/2*8*s*ap*hh);
                    System.out.println();
                }
                case 7->
                {

                    check=false;
                    System.out.println("Exit"); // ChatGpt asked me to add Continue here why as deafaul will not execute either ways right
                }
                default->      
                {                      // error came here as deafult u put as default:, put it as default-> when using enhanced 
                                                     // switch.
                System.out.println("Inavlid Input");
                System.out.println();
            }
            
        }
        in.close();     /* Don't put this inside while loop as then it shows Exception in
                          thread "main" java.lang.IllegalStateException: Scanner closed as because if SCanner object is closed in while loop
            
                                then after that it can't accept any input as it has to keep running.*/
    }

}
}
