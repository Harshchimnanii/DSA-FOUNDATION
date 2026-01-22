import java.util.Arrays;

public class BSinsortedmatrix {
    public static void main(String[] args) {
        int [] [] nums = {
            { 1,2  ,3 ,4 } ,
            { 5, 6 ,7 ,8 } ,
            {9 , 10 ,11 ,12} ,
            {13 ,14,15,16 }           
        };
        int target = 2;
        System.out.println(Arrays.toString(BSin2Dsortedarray(nums , target)));

    }
    // staircase approach
    static int[] BSin2Dsortedarray(int arr[][] , int target){
        // int r = 0;
        // int c = arr.length-1;
        // while(r<arr.length && c >= 0){
        //     if(arr[r][c]==target){
        //         return new int[] {r , c};
        //     }
        //     else if(arr[r][c]< target){
        //         r++;
        //     }
        //     else if(arr[r][c] > target) {
        //         c--;
        //     }

        // }



        // Method 2
        int rows = arr.length;
    int cols = arr[0].length;
    
    int start = 0;
    int end = rows * cols - 1;

    while (start <= end) {
        int mid = start + (end - start) / 2;
        
        // Convert 1D index back to 2D coordinates
        int r = mid / cols;
        int c = mid % cols;

        if (arr[r][c] == target) {
            return new int[]{r, c};
        }
        
        if (arr[r][c] < target) {
            start = mid + 1;
        } else {
            end = mid - 1;
        }
    }
    
    return new int[]{-1, -1};
}
    // static int[] search(int [][] arr , int r , int c){
    //     int start = r;
    //     int end =  c;


    //     while(start<end)
    // }
}
