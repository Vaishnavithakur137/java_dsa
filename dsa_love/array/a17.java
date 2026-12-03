package dsa_love.array;

//missing number in array
//leetcode 268
//{2,1, 0, 4, 3}-> 5
public class a17 {
    // //approach 1 : sum of n numbers - sum of array elements
    // //time complexity : O(n) space complexity : O(1)
    // static int missingNum(int[] arr){
    //     int n = arr.length;
    //     int sum = n * (n+1)/2;
    //     System.out.println("sum = " + sum);
        
    //     int arrSum = 0;
    //     for (int i = 0; i <= n -1; i++){
    //         arrSum += arr[i];
    //     }
    //     System.out.println("arrSum = " + arrSum);   
    //     int missingNum = sum - arrSum;
    //     return missingNum;
    // }

    //approach 2: XOR 
    //if we xor all elements in array and range each number which is present in both xor with itself will be cancelled and only the number which is missing will be returned 
    //time complexity = O(n)
    static int missingNum(int[] arr){
       int xorSum = 0;
       //xor with all array elemnts 
       for (int n : arr){
        xorSum = xorSum ^ n;
       } 
       
       //xor with all elements in thr range
       int n = arr.length;
       for (int i = 0; i <= n ; i++){
        xorSum = xorSum ^ i;
       }

       return xorSum;
    }


    public static void main(String[] args) {
        int arr[] = {2, 1, 0, 4, 3};
        System.out.println(missingNum(arr));
    }
} 
