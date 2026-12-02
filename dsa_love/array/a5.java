package dsa_love.array;

//return sum of positive and negative numbers in array 
// time complexity : O(n)  , space complexity : O(1)

public class a5 {
    static int[] sumPositiveAndNegative(int[] arr){
        int positiveSum = 0;
        int negativeSum = 0;

        for(int i = 0; i < arr.length; i++){
            if(arr[i] > 0){
                positiveSum += arr[i];
            } else {
                negativeSum += arr[i];
            }
        }
        int ans[] = {positiveSum, negativeSum};
        return ans ;
    }

    public static void main(String[] args) {
        int[] arr = {-1, -2, -3, -4, -5};
        int[] result = sumPositiveAndNegative(arr);
        System.out.println("Sum of positive numbers: " + result[0]);
        System.out.println("Sum of negative numbers: " + result[1]);
    }   
}
