import java.util.Scanner;
public class lec13StringBuilder {
    @SuppressWarnings({ "resource", "unused" })
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        StringBuilder sb = new StringBuilder("ankita");
        System.out.println("original string is "+ sb);

        // //charAt
        // System.out.println(sb.charAt(2));

        // //setCharAt
        // sb.setCharAt(0, 'm');
        // System.out.println(sb);

        // // insert
        // sb.insert(0, 'm');
        // System.out.println(sb);

        // //delete
        // sb.delete(0, 2);
        // System.out.println(sb);

        // //append
        // sb.append("t");
        // sb.append("a");
        // System.out.println(sb);

        // sb.insert(0,'A');
        // System.out.println(sb);

        // System.out.println(sb.length());

        // reverse String
        for (int i = 0; i< sb.length()/2;i++){
            int front = i;
            int back = sb.length() - i -1;

            char frontChar = sb.charAt(front);
            char backChar = sb.charAt(back);

            sb.setCharAt(front, backChar);
            sb.setCharAt(back, frontChar);
        }
        System.out.println("reversed string is " + sb);
    }
    
}
