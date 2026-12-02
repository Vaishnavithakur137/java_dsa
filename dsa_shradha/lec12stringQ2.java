import java.util.*;


public class lec12stringQ2 {
   @SuppressWarnings("resource")
public static void main(String args[]) {
     Scanner sc = new Scanner (System.in);
    //  String str = sc.next();
    //  String result = "";

    //  for(int i=0; i<str.length(); i++) {
    //    if(str.charAt(i) == 'e') {
    //      result += 'i';
    //    } else {
    //      result += str.charAt(i);
    //    }
    //  }

    //  System.out.println(result);
    
    System.out.println("enter a string");
    StringBuilder sb = new StringBuilder(sc.next());
    for (int i=0; i<sb.length(); i++){
        if(sb.charAt(i) == 'e'){
            sb.setCharAt(i, 'i');
        }
    }
    System.out.println("new string");
    System.out.println(sb);
    

    }

}