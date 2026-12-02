package dsa_love.array;

//find maximum and minimum element in array
// time complexity : O(n)  , space complexity : O(1)

public class a4 {
    static int getMax(int[] arr){
        int max = arr[0];
        for (int i =1; i < arr.length; i++){
            if (arr[i] > max){
                max = arr[i];
            }
            // //using math library 
            //max = Math.max(max, arr[i]);
        }
        return max;
    }

    static int getMin(int[] arr){
        int min = arr[0];
        for (int i =1; i < arr.length; i++){
            if (arr[i] < min){
                min = arr[i];
            }
        }
        return min;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 4};
        System.out.println(getMax(arr));
        System.out.println(getMin(arr));
    }


}
