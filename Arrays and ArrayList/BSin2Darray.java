import java.util.Arrays;

public class BSin2Darray {
    public static void main(String[] args) {
        // searching in matrices
        int [][] arr = {
            {10 , 20 , 30 , 40} , 
            {15 , 25 , 35 , 45},
            {28 , 29 , 37 , 49},
            {33 , 34 , 38 , 50}};
            int target = 300;
            // int[]result = Binarysearch(arr , target);
            int[]result = search(arr , target);
            
            System.out.println(Arrays.toString(result));

    }
    // method 1 
//     static int[] Binarysearch(int [][] nums , int target){
//         int r = 0;
//         int c = nums.length-1;
//         while(r<nums.length && c >=  0){
//             int mid = r + (c-r)/2;
//             if(nums[r][c]==target){
//                 return new int[]{r,c};
//             }
//             else if(nums[r][c]<target){
//                 r++;
//             }
//             else if(nums[r][c]>target){
//                 c--;
//             }
            
//     }
//     return new int[]{-1,-1};
// }

}

