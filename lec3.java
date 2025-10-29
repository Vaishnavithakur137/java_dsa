import java.util.Scanner;

public class lec3 {
    @SuppressWarnings("resource")
    public static void main(String args []){
        
        // conditional statements 
        // if else 
        Scanner sc = new Scanner(System.in);
        // int age = sc.nextInt();

        // if (age > 18){
        //     System.out.println("Vaishnavi is adult.");
        // }
        // else {
        //     System.out.println("Vaishnavi abhi bacchi hai!");
        // }
        // //int age = 19;

        // odd or even 
        // int A = sc.nextInt();
        // if(A % 2 == 0){
        //     System.out.println("even");
        // }
        // else {
        //     System.out.println("odd");
        // }

        // // two numbers are equal 
        // int a = sc.nextInt();
        // int b = sc.nextInt();
        // if (a == b){ System.out.println(" equal");
        // }
        // else if (a > b){ System.out.println("a is greater");
        // }
        // else { System.out.println("b is greater");
        // }

        // // switch case 
        // int button = sc.nextInt();
        // switch(button){
        //     case 1 : System.out.println("hello");
        //     break;
        //     case 2 : System.out.println("namaste");
        //     break;
        //     case 3 : System.out.println("banjour");
        //     break;
        //     default : System.out.println("invalid button");
       // }

       // calculator 
       int a = sc.nextInt();
       int b = sc.nextInt();
       int op = sc.nextInt();

       switch(op){
        case 1 : System.out.println(a+b);
        break;
        case 2 : System.out.println(a-b);
        break;
        case 3 : System.out.println(a*b);
        break;
        case 4 : if (b==0){
            System.out.println("invalid division");
        }else {
            System.out.println(a/b);
        }
        break;
        case 5 : if(b==0){
            System.out.println("invalid division");
        }else {
            System.out.println(a%b);
        }
        break;
        default : System.out.println("invalid operator");
       }
        
    }
    
}
