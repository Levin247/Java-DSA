import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;
public class randim {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter the row Size:");
        int r=in.nextInt();
        System.out.println("Enter the column Size:");
        int c=in.nextInt();
        System.out.println("Enter the Array Values:");
        int[][] ar=new int[r][c];
        for(int i=0;i<ar.length;i++)
        {
            for(int j=0;j<ar[i].length;j++)
            ar[i][j]=in.nextInt();
        }
        Dr(ar);
        pR();
        in.close();
    }

    static void pR()
    {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter the Limit:");
        int n=in.nextInt();
        System.out.println("Enter Values:");
        ArrayList <Integer> list=new ArrayList<>(n);
        for(int i=0;i<n;i++)
        list.add(in.nextInt());
        System.out.println(list);
        in.close();
    }
    static void Dr(int[][] ar)
    {
        for(int[] ee:ar)
        System.out.println(Arrays.toString(ee));
        for(int i=0;i<ar.length;i++)
        System.out.println(Arrays.toString(ar[i]));
    }

}
