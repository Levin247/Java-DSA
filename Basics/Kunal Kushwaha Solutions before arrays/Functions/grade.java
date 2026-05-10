import java.util.Scanner;// Prgm No.8:Write a program that will ask the user to enter his/her marks 
//(out of 100). Define a method that will display grades according to the marks entered as below:
/*Marks        Grade 
91-100         AA 
81-90          AB 
71-80          BB 
61-70          BC 
51-60          CD 
41-50          DD 
<=40          Fail */
public class grade {
    public static void main(String[] args) {
    Grade();
    }
    static void Grade()
    {
    Scanner in=new Scanner(System.in);
    System.out.println("Enter marks:");
    int marks=in.nextInt();
    System.out.print("Grade: ");
    in.close();
    if(marks%10==0)
    --marks;
    switch(marks/10)
    {
        case 0,1,2,3->
        System.out.print("Fail");
        case 4->
        System.out.print("DD");
        case 5->
        System.out.print("CD");
        case 6->
        System.out.print("BC");
        case 7->
        System.out.print("BB");
        case 8->
        System.out.print("AB");
        case 9->
        System.out.print("AA");
        default->
        System.out.println("Invalid Input");
    }
}
}
    
    

    

    
    
    

