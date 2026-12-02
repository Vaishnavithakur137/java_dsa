import java.util.Scanner;
public class lec15bitManipulation {
    public static void decToBinary(int n)
    {
        // Size of an integer is assumed to be 32 bits
        for (int i = 31; i >= 0; i--) {
            int k = n >> i;
            if ((k & 1) > 0)
                System.out.print("1");
            else
                System.out.print("0");
        }
    }

    public static int binaryToDecimal(int n)
    {
      int dec_num = 0;
      int power = 0;
      while (n > 0) {
        if (n % 10 == 1) {
          dec_num += (1 << power);
        }
        power++;
        n = n / 10;
      }
      return dec_num;
    }

    @SuppressWarnings("resource")
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number");
        int n = sc.nextInt();
        decToBinary(n);
        
        System.out.println(binaryToDecimal(n));
        
        // System.out.println("enter position");
        // int pos = sc.nextInt();

        // //bit mask
        // int bitMask = 1 << pos;

        
        // //get bit
        // if((bitMask & n) == 0){
        //     System.out.println("bit was zero");
        // }else{
        //     System.out.println("bit was one ");
        // }

        
        // //set bit
        // int newNumber = bitMask | n;
        //System.out.println("new number is ");
        // System.out.println(newNumber);

        // // clear bit
        // int notBitMask = ~(bitMask);
        // int newNumber = notBitMask & n;
        // System.out.println("new number is ");
        // System.out.println(newNumber);

        // // update bit 
        // System.out.println("enter bit chaged to ");
        // int setting = sc.nextInt();
        
        // System.out.println("new number is");
        // if (setting == 1){
        //     int newNumber = bitMask | n;
        //     System.out.println(newNumber);
        // }else{
        //     int notBitMask = ~(bitMask);
        //     int newNumber = notBitMask & n;
        //     System.out.println(newNumber);
        // }

        // // toggle a bit 
        // int newNumber = bitMask ^ n;
        // System.out.println("new number is");
        // System.out.println(newNumber);

        
        // // power of two or not (t.c = O(1)) 
        // //power of two have only one set bit (i.e only 1 1 ) hence if we -1 from it makes all 0's 1's. and if we do bitwise & of it its always zer0 
        // int newNumber = n -1;
        // if((newNumber & n) == 0){
        //     System.out.println(n+ " is power of 2");
        // }else {
        //     System.out.println(n+" is not power of 2");
        // }

        // // count set bits 
        // // simple method 1
        // int count = 0;
        // while(n>0){
        //     count = count +( n & 1);
        //     n = n >> 1;
        // }
        // System.out.println(count);

        // // Brian Kernighan's algorithm 
        // //method 2
        // int count =0;
        // while(n > 0){
        //     n &= (n-1);
        //     count++;
        // }
        // System.out.println(count);






        
    }

}