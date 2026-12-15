package dsa_love;

//lec 15 basic maths 
public class basicMaths {
    static boolean checkPrime(int num) {
        // check prime number
        // greater than 1 and factors 1 and itself
        // no need to run loop till n -1 instead sq.root n
        if (num <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;
    }

    static void checkEvenOdd(int num) {
        if (num % 2 == 0) {
            System.out.println("Even");
        } else {
            System.out.println("Odd");
        }
    }

    static int findGcd(int a, int b) {
        // gcd of a number
        // euclidean algorithm
        // gcd(a,b) = gcd (b, a%b)
        // e.g. gcd(18,12) = gcd (12,6) = gcd(6,0) --> 6

        if (b == 0) {
            return a;
        }
        return findGcd(b, a % b);
    }

    static int findLCM(int a, int b) {
        // lcm of a number
        // LCM(a,b) = (a*b)/GCD(a,b)
        return (a * b) / findGcd(a, b);
    }

    static boolean isArmstrong(int num) {
        // armstrong number
        // e.g. 153 -> 1^3 + 5^3 + 3^3 = 1 + 125 + 27 = 153
        int originalNum = num;
        int sum = 0;
        while (num != 0) {
            int digit = num % 10;
            sum += digit * digit * digit;
            num = num / 10;
        }
        if (sum == originalNum) {
            return true;
        }
        return false;
    }

    // find divisor of a number
    // efficient method
    // is perfect number
    // sum of divisors is equal to number e.g. 6 -> 1+2+3+6 = 12
    static boolean isPerfect(int num) {
        int sum = 1;
        System.out.print(1 + " ");
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) {
                System.out.print(i + " ");
                System.out.print(num / i + " ");
                sum += i + (num / i);
            }
        }
        if (sum == num) {
            return true;
        }
        return false;
    }

    static void printPrime(int n) {
        for (int i = 2; i <= n; i++) {
            if (checkPrime(i)) {
                System.out.print(i + " ");
            }
        }
    }

    public static void main(String[] args) {

        // print digits of a number
        // %10 -> modulo 10 gives you last digit
        // /10 -> integer division removes last digit

        // sum of digits

        int num = 53127;
        int sum = 0;
        while (num != 0) {
            int digit = num % 10;
            sum += digit;
            System.out.print(digit + " ");
            num = num / 10;
        }
        System.out.println();
        System.out.println("sum of digits is " + sum);

        // count digits
        int num1 = 123456;
        int count = 0;
        while (num1 != 0) {
            count++;
            num1 = num1 / 10;
        }
        System.out.println(count);

        // reverse a number
        // int num2 = 1234567;
        int num2 = 12321;
        int newNum = 0;
        while (num2 != 0) {
            int digit = num2 % 10;
            newNum = (newNum * 10) + digit;
            num2 = num2 / 10;
        }
        System.out.println(newNum);

        // check palindrome
        if (newNum == 12321) {
            System.out.println("palindrome");
        } else {
            System.out.println("not a palindrome");
        }

        System.out.println(checkPrime(36));
        System.out.println(checkPrime(11));

        checkEvenOdd(35);
        checkEvenOdd(36);

        System.out.println(findGcd(18, 12));
        System.out.println(findGcd(54, 24));

        System.out.println(findLCM(18, 12));
        System.out.println(findLCM(54, 24));

        System.out.println(isArmstrong(153));

        System.out.println(isPerfect(6));
        System.out.println(isPerfect(28));

        printPrime(100);
        System.out.println();

    }

}
