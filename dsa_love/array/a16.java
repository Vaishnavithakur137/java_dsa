package dsa_love.array;

import java.util.Arrays;

//love babbar lec 29
//sort and array of 0s, 1s 
//{1,0,1,1,0,0,1} -> {0,0,0,1,1,1,1}

public class a16 {
    // //approach 1 : count zeros and 1 s and then fill the array
    // //time complexity : O(n) space complexity : O(1)
    // static void sort(int arr[]) {
    //     int count0 = 0 ;
    //     int count1 = 0;

    //     for(int i = 0 ; i < arr.length ; i++) {
    //         if(arr[i] == 0) {
    //             count0++;
    //         } else {
    //             count1++;
    //         }
    //     }
    //     for(int i = 0 ; i < count0 ; i++) {
    //         arr[i] = 0;
    //     }
    //     for(int i = count0 ; i < arr.length ; i++) {
    //         arr[i] = 1;     
    //     }
    // } 

    // //approach 2 : collection framework 
    // //time complexity : O(n log n) space complexity : O(n)
    // static void sort(int arr[]) {
    //     Arrays.sort(arr);
    // }

    //approach 3 : two pointer approach
    //time complexity : O(n) space complexity : O(1)
    //3 observations :
    //1. if arr[i] = 0 i++
    //2. if arr[j] = 1 j--
    //3. if arr[i] = 1 and arr[j] = 0 swap

    static void sort(int arr[]) {
        int i = 0;
        int j = arr.length -1;
        while(i < j){
            if (arr[i] == 1 && arr[j]==0){
                // //swap
                // int temp = arr[i];
                // arr[i] = arr[j];
                // arr[j] = temp;

                //or better 
                arr[i] = 0;
                arr[j] = 1;
                i++;
                j--;  
            }
            if (arr[i] == 0){
                i++;
            }
            if (arr[j]==1){
                j--;
            }
        }
    }


    public static void main(String[] args) {
        int arr[] = {1,0,1,1,0,0,1};
        sort(arr);
        for(int i = 0 ; i < arr.length ; i++) {
            System.out.print(arr[i] + " ");
        }
    }

}

