package dsa_love.array;

//find first unsorted element in array
// time complexity : O(n)  , space complexity : O(1)
public class a7 {
    
    // arr[i+1] > arr[i]  => sorted for ascending order 

    static int unsortedElement(int[] arr){
        for (int i = 0; i < arr.length-1; i++){
            if (arr[i+1] < arr[i]){
                return arr[i+1];
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 5, 4, 6};
        int result = unsortedElement(arr);
        if (result != -1) {
            System.out.println("First unsorted element: " + result);
        } else {
            System.out.println("Array is sorted.");
        }
    }
}
