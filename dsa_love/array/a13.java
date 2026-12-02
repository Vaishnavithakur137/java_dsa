package dsa_love.array;

import java.util.HashMap;

//find mode of array elements
//time complexity O(n) , space complexity O(n)
public class a13 {
    //number to frquency mapping 
    //HASH MAP - key value pair 
    static void findMode(int[] arr)
    {
        int maxFreq = -1;
        int maxFreqNum = -1;
        //if number is not present then add its entry and save its frequency as 1
        //if number is present then update its frequency by 1 
       HashMap<Integer, Integer> map = new HashMap<>();
       for (int num:arr){
            map.put(num, map.getOrDefault(num, 0) + 1);
       }

       for (int key: map.keySet()){
            System.out.println(key + "-> " + map.get(key));
       }

       for (int key: map.keySet()){
            int currentKeyFreq = map.get(key);
            if (currentKeyFreq > maxFreq){
                maxFreq = currentKeyFreq;
                maxFreqNum = key;
            }

       }
       System.out.println("Mode is : " + maxFreqNum + " with frequency : " + maxFreq);
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 1, 2, 3, 4, 5, 1};
        findMode(arr);
    }  
}
