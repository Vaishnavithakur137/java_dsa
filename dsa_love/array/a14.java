package dsa_love.array;

import java.util.HashMap;

//identify elements with highest and lowest frequency 
//time complexity O(n) , space complexity O(n)
public class a14 {
    static void findHighestAndLowestFrequency(int[] arr){
        int maxFreq = -1;
        int minFreq = Integer.MAX_VALUE;
        int maxFreqNum = -1;
        int minFreqNum = -1;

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
            if (currentKeyFreq < minFreq){
                minFreq = currentKeyFreq;
                minFreqNum = key;
            }
        }
        System.out.println("Element with highest frequency is : " + maxFreqNum + " with frequency : " + maxFreq);
        System.out.println("Element with lowest frequency is : " + minFreqNum + " with frequency : " + minFreq);
    }

    public static void main(String[] args) {
        int[] arr = {1, 1, 1, 1, 1, 2, 2, 3 };
        findHighestAndLowestFrequency(arr);
    }
    
}
