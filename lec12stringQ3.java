import java.util.Scanner;

public class lec12stringQ3 {
    @SuppressWarnings({ "resource" })
    public static void main(String args[]) {
     Scanner sc = new Scanner (System.in);

    //  String email = sc.next();
    //  String userName = "";

    //  for(int i=0; i<email.length(); i++) {
    //    if(email.charAt(i) == '@') {
    //     break;
    //    } else {
    //      userName += email.charAt(i);
    //    }
    //  }
    //  System.out.println(userName);

    StringBuilder sb = new StringBuilder(sc.nextLine());
    for (int i=0; i< sb.length(); i++){
        if(sb.charAt(i) == '@'){
            sb.delete(i, sb.length());
        }
    }
    System.out.println(sb);

    }



     


} 

