public class lec16selectionSort {
    public static void printArray(int arr[]){
        for (int i=0; i< arr.length; i++){
            System.out.print(arr[i]+ ",");
        }
        System.out.println();
    }

    public static void main(String args[]){
        int arr[] = {7,8,3,1,2};
        //selection sort
        for (int i=0; i<arr.length-1;i++){     
            // n-1 times iteration 
            int smallest = i;
            // for smallesst number 
            for (int j=i+1; j<arr.length; j++){
                // swapping is done for only remaining elements hence n-i-1
                if(arr[smallest] > arr[j]){
                    smallest =j;
                }
            }
            //swap
            int temp = arr[smallest];
            arr[smallest] = arr[i];
            arr[i] = temp;
        }
        System.out.println("sorted in ascending order ");
        printArray(arr);
        
    }
    
}
