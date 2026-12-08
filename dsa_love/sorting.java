package dsa_love;

//lec 35 - sorting 
public class sorting {

    // bubble sort
    // comparision based sorting algorithm
    // sorting in multiple iterations
    // time complexity = O(N^2)
    // space complexity = O(1)

    static int[] bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        return arr;
    }

    // selection sort - minimum value place at right position
    // min index at start then checks and gets updated till get minimum value
    // then swap
    // total n-1 passes
    // space complexity = O(1)
    // time complexity = O(N^2)

    static int[] selectionSort(int[] arr) {
        int n = arr.length;
        // loop for rounds
        for (int i = 0; i < n - 1; i++) {
            int min = i;
            // inner loop for comaparison arr[j] < arr[min]
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[min]) {
                    min = j;
                }
            }
            // swap
            int temp = arr[i];
            arr[i] = arr[min];
            arr[min] = temp;
        }
        return arr;
    }

    // insert unsorted in sorted part
    // current val < prev value ==> keep comapring
    // current val > prev value ==> stop and insert current value after prev value
    // time complexity = O(N^2)
    // space complexity = O(1)
    static int[] insertionSort(int[] arr) {
        int n = arr.length;
        for (int i = 1; i < n; i++) {
            int current = arr[i];
            int j = i - 1;
            // shift
            while (j >= 0 && current < arr[j]) {
                arr[j + 1] = arr[j];
                j--;
            }
            // placement
            arr[j + 1] = current;
        }
        return arr;

    }

    public static void main(String[] args) {
        int[] nums = { 1, 3, 8, 2, 0, 5 };
        // int[] result = bubbleSort(nums);
        // int[] result = selectionSort(nums);
        int[] result = insertionSort(nums);

        for (int i = 0; i < result.length; i++) {
            System.out.print(result[i] + ",");
        }
        System.out.println();

    }

}
