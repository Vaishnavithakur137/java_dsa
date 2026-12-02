package dsa_love.array;

//count zeros and ones in array
// time complexity : O(n)  , space complexity : O(1)

public class a6 {
    static int [] countZerosOnes(int[] arr){
        int countZero = 0;
        int countOne = 0;

        for(int i = 0; i < arr.length; i++){
            if(arr[i] == 0){
                countZero++;
            } else if(arr[i] == 1){
                countOne++;
            }
        }
        int ans[] = {countZero, countOne};
        return ans ;
    }

    public static void main(String[] args) {
        int[] arr = {0, 1, 0, 1, 1, 0, 1};
        int[] result = countZerosOnes(arr);
        System.out.println("Count of zeros: " + result[0]);
        System.out.println("Count of ones: " + result[1]);
    }
    
}
