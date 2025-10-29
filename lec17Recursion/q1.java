package lec17Recursion;

public class q1 {
    // tower of hanoi
    public static int towerOfHanoi(int n, String source, String helper, String destination){
        int count =0;
        if(n==1){
            System.out.println("transfer disk " + n + " from " + source + " to " + destination);
            return 1;
        }
        count += towerOfHanoi(n-1, source, destination, helper);
        System.out.println("transfer disk " + n + " from " + source + " to " + destination);
        count ++;
        count += towerOfHanoi(n-1, helper, source, destination);
        return count;

    }
    public static void main(String args[]){
        int n=3;
        System.out.println(towerOfHanoi(n, "S", "H", "D"));

    }
    
}
