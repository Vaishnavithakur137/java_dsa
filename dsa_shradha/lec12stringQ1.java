import java.util.Scanner;

public class lec12stringQ1 {
    @SuppressWarnings("resource")
    public static void main(String args[]) {
    Scanner sc = new Scanner (System.in);
    System.out.println("enter size ");
     int size = sc.nextInt();

     String array[] = new String[size];

    // int totalLength = 0;

    //  for (int i = 0; i< size; i++){
    //     array[i] = sc.next();
    //     totalLength += array[i].length();
    //  }

    //  System.out.println(totalLength);

    StringBuilder sb = new StringBuilder();
    System.out.println(sb);
    System.out.println("enter elements of array (strings)");
    for (int i =0; i < size; i++){
        array[i] = sc.next();
        sb.append(array[i]);
    }
    
    System.out.println("total length is");
    System.out.println(sb.length());



    }
}
