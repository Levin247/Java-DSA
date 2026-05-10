import java.util.Arrays;
public class xyz
{
    public static void main(String[] args) {
        
        int[][] image={
            {1,1,0},
            {0,0,1},
            {1,0,0}
        };
        int n=image.length;
        int[][] arr=new int[n][n];

    /*for(int i=0;i<image.length;i++)
    {
        int h=0;
        for(int j=image[i].length-1;j>=0;j--)
        {
            image[i][h]=image[i][j];
            h++;
        }
        /*System.out.println(Arrays.toString(image)); /*See this is that Arrays.toString(image) prints adresses and 
    
        not the actual 2D array, so we need to use Arrays.deepToString(image) */

        /*for(int m=0;m<image.length;m++)
        {
            for(int j=0;j<image[m].length;j++)
            {
                image[m][j]=(image[m][j]==0)?1:0;
            }
        }

        System.out.println(Arrays.deepToString(image)); // This will print the actual 2D array*/


        for(int i=0;i<image.length;i++)
        {
            int h=0;
            for(int j=image[i].length-1;j>=0;j++)
            {
                arr[i][h]=image[i][j];
                h++;
            }
        }
       System.out.println(Arrays.deepToString(arr)); 
}
}

