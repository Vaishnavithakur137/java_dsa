package dsa_love.array;

//search for an element in array (linear search)
// time complexity : O(n)  , space complexity : O(1)

//logic is check one by one if the lement present is equal to the given element or not

public class a3 {
    static boolean searchElement(int[] arr, int n){
        for(int i =0; i < arr.length; i++){
            if(arr[i] == n){
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 4};
        System.out.println(searchElement(arr, 7));
    }

}
