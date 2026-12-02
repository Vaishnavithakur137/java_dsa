package dsa_love.array;

//love babbar lec 27 
//find average of array elements
// time complexity : O(n)  , space complexity : O(1)

public class a1 {

    static double getAverage(int arr[]){
        double sum =0;
        for (int i : arr){
            sum += i;
        }
        return sum/arr.length;
    }
    public static void main(String[] args) {
        int[] arr = {1, 2, 4};
        System.out.println(getAverage(arr));
    }
}