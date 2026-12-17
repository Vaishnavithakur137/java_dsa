package dsa_love.binarySearchAlgo;

//lec45 

// ROTI PARATHA SPOJ problem 
// n paratha to be cooked bu i cooks 
// r is rank of cook --> rank determines how fast a cook is 
// so a cook with rank 1 takes 1 min to make 1 paratha  -> 1,2,3.. for each respective paratha 
// cook with rank 2 takes 2 min to make 1 paratha -> 2,4,6,8... for each respective paratha 
//each cook can cook 1 paratha at a time 
// find minimum time for cooking n parathas 
// minimize time T 

//time complexity :- O(N*MlogM) 
//M = maxTime  
// space complexity :- O(1) 

public class b10 {
    static int minTimeToCookParatha(int p, int n, int[] cookRanks) {
        // p = number of paratha
        // n = no. of cooks
        // cookRanks[] = ranks of cooks

        // find serach space
        int start = 1;
        int end = 0;
        int ans = -1;

        int maxRank = Integer.MIN_VALUE;
        for (int i = 0; i < cookRanks.length; i++) {
            maxRank = Math.max(maxRank, cookRanks[i]);
        }
        end = maxRank * (p * (p + 1) / 2);

        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (isPossible(mid, p, cookRanks, n)) {
                ans = mid;
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }
        return ans;
    }

    static boolean isPossible(int maxTime, int p, int[] cookRanks, int n) {
        int totalParatha = 0;
        // ek ek karke har cook ke pas jayege itne time me kitne parathe bana asakte ho
        // puch k aayege
        for (int i = 0; i < cookRanks.length; i++) {
            int currentCookRank = cookRanks[i];
            int timeTaken = 0;
            int j = 1;

            // if currentcookrank is r
            // then r + 2r+3r .. like thsi will be cook time
            while (timeTaken <= maxTime) {
                if ((timeTaken + j * currentCookRank) <= maxTime) {
                    timeTaken = timeTaken + j * currentCookRank;
                    totalParatha++;
                    j++;
                } else {
                    // current cook nahi bana sakti
                    break;
                }
            }
            if (totalParatha >= p)
                return true;
        }

        if (totalParatha >= p)
            return true;
        else
            return false;
    }

    public static void main(String[] args) {
        int p = 10;
        int n = 4;
        int arr[] = { 1, 2, 3, 4 };
        System.out.println(minTimeToCookParatha(p, n, arr));
    }

}
