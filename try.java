class Solution {

   
    public static void main(String args[]){
         
        int [] nums = {1, 2, 3};

        int newNums[] = new int [nums.length];

        for (int i=0; i<nums.length; i++){
            for(int j=0; j<newNums.length; j++){
                if(nums[i] == newNums[j]){
                    System.out.println("true");
                }else{
                    for(int k=0; k< newNums.length; k++){
                        newNums[k] = nums[i];
                    }

                }
            }
        }
    }
    
}
