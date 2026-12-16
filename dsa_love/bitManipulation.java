package dsa_love;

import java.rmi.server.Operation;

//lec 26
public class bitManipulation {
    public static int countSetBits(int n) {
        // Brian Kernighan: O(number of set bits).
        int count = 0;
        while (n != 0) {
            n = n & (n - 1);
            count++;
        }
        return count;
    }

    public static void main(String[] args) {
        // int 4 byte (1 byte = 8 bits) --> 32 bits
        // so a number will be stored in memory in 32 bits
        // rightmost is least significant bit
        // leftmost is most significant bit
        // bitwise operator are fastest

        // bitwise & (AND)
        // bitwise | (OR)
        // bitwise ^ (XOR)
        // bitwise ~ (NOT)
        // bitwise << (left shift)
        // bitwise >> (right shift)
        // bitwise >>> unsigned right shift

        // & and ^ work the same for positive numbers
        // but for negative numbers they work differently

        int num = 5;
        // binary of 5 is 101
        // stored as 00000000 00000000 00000000 00000101

        System.out.println(" num " + num);

        // left shift operator

        int shifted = num << 1; // same as num * 2
        System.out.println(" << 1 " + shifted);

        int shifted2 = num << 2; // same as num * 4
        System.out.println(" << 2 " + shifted2);

        int shifted3 = num << 3; // same as num * 8
        System.out.println(" << 3 " + shifted3);

        // right shift operator

        int shifted4 = num >> 1; // same as num / 2
        System.out.println(" >> 1 " + shifted4);

        int shifted5 = num >> 2; // same as num / 4
        System.out.println(" >> 2 " + shifted5);

        // And & operator
        // 1 & 1 = 1
        // 1 & 0 = 0
        // 0 & 1 = 0
        // 0 & 0 = 0
        int num1 = 5;
        int num2 = 6;
        System.out.println(" AND " + (num1 & num2));

        // OR | operator
        // 1 | 1 = 1
        // 1 | 0 = 1
        // 0 | 1 = 1
        // 0 | 0 = 0
        System.out.println(" OR " + (num1 | num2));

        // XOR ^ operator
        // same == 0
        // 1 ^ 1 = 0
        // 1 ^ 0 = 1
        // 0 ^ 1 = 1
        // 0 ^ 0 = 0
        System.out.println(" XOR " + (num1 ^ num2));

        // NOT ~ operator
        // 5 --> -6 how ??

        // leftmost bit is sign bit
        // if 1 then negative number
        // if 0 then positive number

        // value of a negative number is its two complement
        // when we see sign bit is 1 that means a negative number
        // we find 2's complement of that negative number
        // and that is the value with negative sign of ~num1

        System.out.println(" NOT " + (~num1));

        // 1's complement : flip all the bits
        // 00000000 00000000 00000000 00000101
        // 11111111 11111111 11111111 11111010
        System.out.println(" 1's complement " + (~num1));

        // 2's complement : flip all the bits and add 1
        // 11111111 11111111 11111111 11111010
        // +1
        // 11111111 11111111 11111111 11111011
        System.out.println(" 2's complement " + (~num1 + 1));

        // even or odd
        // if last bit is 1 then odd
        // if last bit is 0 then even

        // num & 1 is 0 then even and 1 then odd

        if ((num1 & 1) == 1) {
            System.out.println(" num 1 is odd ");
        } else {
            System.out.println(" num 1 is even ");
        }

        if ((num2 & 1) == 0)
            System.out.println(" num 2 is even ");
        else
            System.out.println(" num 2 is odd ");

        // power of 2
        // if a number is power of 2 then it will have only one set bit
        // if a number is power of 2 then num & (num-1) is 0

        int num3 = 16;
        int num4 = 17;

        // brute force
        int count = 0;
        while (num3 != 0) {
            if ((num3 & 1) == 1) {
                // set bit mil gayi
                count++;
            }
            // do right shift
            num3 = num3 >> 1;
        }
        System.out.println(" set bit count in 16 " + count);
        if (count == 1) {
            System.out.println(" 16 is power of 2 ");
        } else {
            System.out.println(" 16 is not power of 2 ");
        }

        if (num4 != 0 && (num4 & (num4 - 1)) == 0) {
            System.out.println(" 17 is power of 2 ");
        } else {
            System.out.println(" 17 is not power of 2 ");
        }

        // swap number using xor
        // a ^ 0 = a
        // a ^ a = 0
        int a = 5;
        int b = 10;
        a = a ^ b; // a = 5 ^ 10 = 0101 ^ 1010 = 1111
        b = a ^ b; // b = 1111 ^ 1010 = 1111 ^ 1010 = 0101 = 5
        a = a ^ b; // a = 1111 ^ 5 = 1111 ^ 0101 = 1010 = 10
        System.out.println(" a " + a);
        System.out.println(" b " + b);

        // find number which is only once and all numbers are twice
        // xor all numbers
        int[] nums = { 1, 2, 3, 1, 2 };
        int result = 0;
        for (int i = 0; i < nums.length; i++) {
            result = result ^ nums[i];
        }
        System.out.println(" unique element " + result);

        // remoce last set bit
        // num & (num-1);
        int num5 = 10;
        System.out.println(" removed last set bit " + (num5 & (num5 - 1)));

        // get last set bit
        // num & (-num)
        System.out.println(" get last set bit " + (num5 & (-num5)));

        // count set bits
        int num6 = 10;
        System.out.println(" count set bits " + countSetBits(num6));

        // Operation Formula
        // Check bit (n & (1 << i)) != 0
        // Set bit n | (1 << i)
        // Clear bit n & ~(1 << i)
        // Toggle bit n ^ (1 << i)

        // set bit - 0 indexed position from right to left
        int num7 = 10; // 1010
        int i = 0; // position
        if ((num7 & (1 << i)) != 0) {
            System.out.println("Set");
        } else {
            System.out.println("Not Set");
        }

        System.out.println("set " + (num7 = num7 | (1 << i))); // set bit
        System.out.println("unset " + (num7 = num7 & ~(1 << i))); // unset bit

        // toggle bit
        System.out.println(num7);
        System.out.println("toggle " + (num7 = num7 ^ (1 << i))); // toggle bit

    }

}
