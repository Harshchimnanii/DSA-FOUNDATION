import java.util.Arrays;

public class Bubblesort{
    // Ques link = "https://www.geeksforgeeks.org/problems/bubble-sort/1"
    public static void main(String[] args) {
        int demoarr[] = {9, 9, 41, 11, 2, 11, 12, 28, 10, 15, 4, 16, 48, 48};
        System.out.println(Arrays.toString(bubbleSort(demoarr)));
    }
    static int[] bubbleSort(int[] arr) {
        // code here
        for (int i = 0; i < arr.length-1-i; i++) {
            if(arr[i-1]>=arr[i]){
                int temp = arr[i] ;
                arr[i] = arr[i+1] ;
                arr[i+1] = temp ;
            }
            else{
                continue;
            }
        }
        return arr;
    }
}


