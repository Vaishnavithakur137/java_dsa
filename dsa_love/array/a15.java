package dsa_love.array;

//print union of array elements
//time complexity O(n^2) , space complexity O(1)
public class a15 {
    static void union(int[] arr1, int[] arr2){
        for (int i = 0; i < arr1.length; i++) {
            System.out.print(arr1[i] + " ");
        }
        for (int j = 0; j < arr2.length; j++) {
            boolean isPresent = false;
            for (int i = 0; i < arr1.length; i++) {
                if (arr2[j] == arr1[i]){
                    isPresent = true;
                    break;
                }
            }
            if (!isPresent){
                System.out.print(arr2[j] + " ");
            }
        }
    }

    public static void main(String[] args) {
        int arr1[] = {1, 2, 3, 4, 5};
        int arr2[] = {3, 4, 5, 6, 7};
        union(arr1, arr2);
    }
    
}
