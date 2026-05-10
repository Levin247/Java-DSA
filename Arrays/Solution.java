import java.util.ArrayList;
class Solution {
    public static void main(String[] args) {
        int[][] nums1={{1,2},{2,3},{4,5}};
        int[][] nums2={{1,4},{3,2},{4,1}};

        System.out.println(mergeArrays(nums1,nums2));
    }

    static ArrayList<ArrayList<Integer>> mergeArrays(int[][] nums1, int[][] nums2) {

        ArrayList<ArrayList<Integer>> matrix=new ArrayList<>();

        int start=0;
    
        for(int i=0;i<nums1.length;i++)
        {
            int k=0;

            if(nums1[i][start]==nums2[i][start])
            {
                int sum=nums1[i][1]+nums2[i][1];
                matrix.add(new ArrayList<>());
                matrix.get(k).add(0,nums1[i][start]);
                matrix.get(k).add(1,sum);
                k++;
            }
            
            else if(nums1[i][start]<nums2[i][start])
            {
                matrix.add(new ArrayList<>());
                matrix.get(k).add(0,nums1[i][start]);
                matrix.get(k).add(1,nums1[i][1]);
                k++;


                matrix.add(new ArrayList<>());
                matrix.get(i+1).add(0,nums2[i][start]);
                matrix.get(i+1).add(1,nums2[i][1]);
                k++;
            }
            else
            {

                matrix.add(new ArrayList<>());
                matrix.get(k).add(0,nums2[i][start]);
                matrix.get(k).add(1,nums2[i][1]);
                k++;

                
                matrix.add(new ArrayList<>());
                matrix.get(k).add(0,nums1[i][start]);
                matrix.get(k).add(1,nums1[i][1]);
                k++;
            }

           
        }
         return matrix;
    }
}