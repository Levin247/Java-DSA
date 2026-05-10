import java.util.ArrayList;
import java.util.Scanner;// This whole code needs to be asked as full of doubts.
public class MultiArraList { // We can create Multi-dimensional Array List like Multi-Dimensional Arrays.
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
       ArrayList<ArrayList<Integer>> list=new ArrayList<>();
       //Initialization
       for(int i=0;i<3;i++)
       list.add(new ArrayList<>());// Just ask about this.For Sure you need to ask about this.

       //Add Elements
       for(int i=0;i<3;i++)
       for(int j=0;j<3;j++)
       list.get(i).add(in.nextInt());// It's saying here get the list at index number 0.

       System.out.println(list);
       in.close();
       /*Output:
        1 2 3 4 5 6 7 8 9
        [[1, 2, 3], [4, 5, 6], [7, 8, 9]]
        */

        //*****************NOTEBOOKKK********************************** */
    }
}
