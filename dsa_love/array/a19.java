package dsa_love.array;

//HW
//sort 0's, 1's and 2's 
//leetcode 75

public class a19 {
    // approach 1 : count all and fill in array
    // time complexity : O(N) & space complexity : O(1)
    static void sort(int arr[]) {
        int count0 = 0;
        int count1 = 0;
        int count2 = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 0) {
                count0++;
            } else if (arr[i] == 1) {
                count1++;
            } else {
                count2++;
            }
        }
        for (int i = 0; i < count0; i++) {
            arr[i] = 0;
        }
        for (int i = count0; i < count0 + count1; i++) {
            arr[i] = 1;
        }
        for (int i = count0 + count1; i < arr.length; i++) {
            arr[i] = 2;
        }
    }

    public static void main(String[] args) {
        int arr[] = { 1, 0, 1, 2, 1, 0, 2, 0, 1, 2 };
        sort(arr);
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }

}
