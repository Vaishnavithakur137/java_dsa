package dsa_love.array;

//love babbar lec 28 
//reverse an array 
//time complexity : O(n)  , space complexity : O(1)

public class a11 {
    // //my approach simple swap first and last element and then second and second last element and so on
    // static int[] reverseArray(int [] arr){
    //     for (int i = 0 ; i<arr.length/2; i ++){
    //         int temp = arr[i];
    //         arr[i] = arr[arr.length - 1 - i];
    //         arr[arr.length - 1 - i] = temp;
    //     }
    //     return arr;
    // }

    //better approach 
    // 2 pointer approach : one points from start and other from end and swap them and move the pointers towards each other until they meet
    //time complexity : O(n/2) = O(n)  , space complexity : O(1)
    static int[] reverseArray(int [] arr){
        // swap 
        // i ko aage badhao and j ko piche lao 
        int i = 0;
        int j = arr.length - 1;
        while (i <= j){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
        //return reveersed array
        return arr;
    }
    
    public static void main(String[] args) {
        int [] arr = {1,2,3,4,5};
        int [] ans = reverseArray(arr);
        for (int i : ans){
            System.out.print(i + " ");
        }
    }
}
