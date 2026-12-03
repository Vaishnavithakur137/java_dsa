package dsa_love.array;

//find unique number in array
//time complexity : O(N)
//space complexity : O(1)
public class a18 {
    static int uniqueElement(int[] arr) {
        int xorSum = 0;
        // xor with all array elemnts
        for (int n : arr) {
            xorSum = xorSum ^ n;
        }
        return xorSum;
    }

    public static void main(String[] args) {
        int[] arr = { 2, 2, 1, 1, 4, 4, 3, 3, 6 };
        System.out.println(uniqueElement(arr));
    }
}
