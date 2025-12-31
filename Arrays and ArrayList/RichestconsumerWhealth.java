public class RichestconsumerWhealth {
    // Q 1672
    public static void main(String[] args) {
        int arr [][] =  {
            {1, 2, 3},
            {4, 5, 6 , 0},
            {7, 8, 9 , 33 , 12},
            {22, 11, 19}
        };
        System.out.println(maximumWealth(arr));


    }
    static int maximumWealth(int[][] accounts) {
        int [] oneforall = new int [accounts.length];
        for (int i = 0; i < accounts.length; i++) {
            int paise = 0;
            for (int j = 0; j < accounts[i].length; j++) {
                paise += accounts[i][j];
            }
            oneforall[i] = paise;
        }
        int max = oneforall[0];
        for (int j = 0; j < oneforall.length; j++) {
            if(max<oneforall[j]){
                max = oneforall[j];

            }
        }
        return max;
    }
}
