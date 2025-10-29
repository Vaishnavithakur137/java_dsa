package lec17Recursion;

public class q4 {
    public static boolean sortedArray(int arr[], int idx){
        if(idx == arr.length-1){
            return true;
        }
        // if(arr[idx] < arr[idx+1]){
        //     return sortedArray(arr, idx+1);
        // }else {
        //     return false;
        // }
        // // two methods to write the same ....
        if(arr[idx] >= arr[idx+1]){
            return false ;
        }else {
            return sortedArray(arr, idx+1);
        }
    }
    public static void main(String args[]){
        int arr[] = { 1,2,3,4,5};
        System.out.println(sortedArray(arr, 0));

    }
    
}
