import java.util.Scanner;
public class revision_3 {//Learning Enhanced Switch
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter a day of the week(1-7):");
        int day=in.nextInt();
        switch(day)
        {
            /*case 1->/*If more than one statement is to be excuted for enhanced switch case use curly braces
            compulsorily 
            {
            System.out.println("Monday");
            System.out.println("Start of the week!");
            }
            case 2->System.out.println("Tuesday");
            case 3->System.out.println("Wednesday");
            case 4->System.out.println("Thursday");
            case 5->System.out.println("Friday");
            case 6->System.out.println("Saturday");
            case 7->System.out.println("Sunday");
            default->System.out.println("Invalid day");*/


           /*case 1:
            System.out.println("Monday");
            break;
            case 2:
            System.out.println("Tuesday");
            break;
            case 3:
            System.out.println("Wednesday");
            break;
            case 4:
            System.out.println("Thursday");
            break;
            case 5:
            System.out.println("Friday");
            break;
            case 6:
            System.out.println("Saturday");
            break;
            case 7: For more than more statement in normal switch we don't need curly braces.
            System.out.println("Sunday");
            System.out.println("End of the week!");
            break;
            default:
            System.out.println("Invalid day");*/


            case 1,2,3,4,5->System.out.println("Weekday");
            case 6,7->System.out.println("Weekend");
            default->System.out.println("Invalid day");
        }

            System.out.printf("Perimeter is:%.2f units",2*Math.PI);
            in.close();
        }
        
    }
    

