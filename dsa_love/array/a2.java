package dsa_love.array;

//multiply each element of array by 10
// time complexity : O(n)  , space complexity : O(n)

public class a2 {
    static int[] multiplyByTen(int [] arr){
        int size = arr.length;
        int newArr[] = new int[size];

        //4 steps : 1. travel array 2. get elemnt 3. multiply by 10  4. store in new array 
        for (int i = 0; i < size; i++){
            int element = arr[i];
            int newElement = element * 10;
            newArr[i] = newElement;
        }
        return newArr;
    }
     public static void main(String[] args) {
        int[] arr = {1, 2, 4};
        int[] result = multiplyByTen(arr);
        for (int i : result) {
            System.out.print(i + " ");
        }
    }

}
