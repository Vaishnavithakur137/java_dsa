package dsa_love.array;
//HW
//print array intersection elements 
//time complexity O(n^2), space complexity O(1)
//if we return array then we need to create new array and return it but here we are just printing the intersection elements so no need to create new array
public class a9 {

    static void intersection(int[] arr1, int []arr2){
        for (int i = 0; i < arr1.length; i++) {
            for (int j = 0; j < arr2.length; j++) {
                if (arr1[i] == arr2[j]) {
                    System.out.print(arr1[i] + " ");
                }
            }
        }
        
    }

    public static void main(String[] args) {
        int arr1[] = {1, 2, 3, 4, 5};
        int arr2[] = {3, 4, 5, 6, 7};
        intersection(arr1, arr2);
    }
}
