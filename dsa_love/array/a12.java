package dsa_love.array;

//shift array elements by 1 position right
// {1,2,3,4,5} -> {5,1,2,3,4}

// left shift 
//{1,2,3,4,5} -> {2,3,4,5,1}

//HW : shift array by k positions 
//{1,2,3,4,5} -> {4,5,1,2,3}  k = 2

public class a12 {
    //time complexity O(n) , space complexity O(1)
    static int [] shiftArrayRight(int[] arr){

        //if i move from 0 to arr length value of second will be lost when i copy first element to second position 
        // so i need to move from last to first 
        // i-1 will be the new position of i
        // in the start i store the last element in a temp variable 

        int temp = arr[arr.length - 1];
        for (int i = arr.length - 1; i > 0; i--){
            arr[i] = arr[i-1];
        }
        arr[0] = temp;
        return arr;
    }

    //time complexity O(n) , space complexity O(1)
    static int [] shiftArrayLeft(int[] arr){

        //if i move from 0 to arr length value of second will be lost when i copy first element to second position 
        // so i need to move from first to last 
        // i+1 will be the new position of i
        // in the start i store the first element in a temp variable 

        int temp = arr[0];
        for (int i = 0; i < arr.length - 1; i++){
            arr[i] = arr[i+1];
        }
        arr[arr.length - 1] = temp;
        return arr;
    }

    //time complexity O(n) , space complexity O(k)
    static int [] shiftArrayRightByK(int[] arr, int k){
        //create k size array stor last k elements in it 
        int[] temp = new int[k];
        for (int i = 0; i < k; i++){
            temp[i] = arr[arr.length - k + i];
        }

        //shift the array to right by k positions
        for (int i = arr.length - 1; i >= k; i--){
            arr[i] = arr[i-k];
        }

        //copy temp at start of array 
        for (int i = 0; i < k; i++){
            arr[i] = temp[i];
        }
        return arr;
    }
      
    
    public static void main(String[] args) {
        int [] arr = {1,2,3,4,5,6,7,8};
        int [] ans = shiftArrayRight(arr);
        for (int i : ans){
            System.out.print(i + " ");
        }

        System.out.println();
        int [] ans2 = shiftArrayLeft(arr);
        for (int i : ans2){
            System.out.print(i + " ");
        }
        
        System.out.println(); 
        int [] ans3 = shiftArrayRightByK(arr, 5);
        for (int i : ans3){
            System.out.print(i + " ");
        }
    }
    
}
