package dsa_love.array;
//HW
//print alternate extreme elements of an array
//time complexity O(n), space complexity O(1)

public class a10 {

    // //my approach 
    // static void printAlternateExtremes(int[] arr){
    //     for(int i = 0; i < arr.length/2 ; i ++){
    //         System.out.print(arr[i]+ " " + arr[arr.length - 1 - i]+ " ");
    //     }
    // }

    //better approach 
    // in lec 28 
    // 2 pointer approach : one points from start and other from end and print them and
    //time complexity O(n), space complexity O(1)
    static void printAlternateExtremes(int[] arr){
        int i = 0;
        int j = arr.length - 1;
        while (i <= j){
            if (i == j){
                System.out.println(arr[i] + " ");
                break;
            }else {
                System.out.println(arr[i]);
                System.out.println(arr[j]);

            }
            i++;
            j--;
        } 
    }


    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,8};
        printAlternateExtremes(arr);
    }
    
}
