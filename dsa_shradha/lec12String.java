import java.util.Scanner;
public class lec12String {
    @SuppressWarnings({ "unused", "resource" })
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        String name = "vaishnavi";
        // String name = sc.nextLine();
        System.out.println(name);

        // // concatenation
        String firstName = "Vaishnavi";
        String lastName = " Thakur";
        String fullName = firstName + lastName;
        System.out.println(fullName);
        // System.out.println(firstName+lastName);
        
        // .length function to print length
        System.out.println(name.length());

        //charAt for accessing characters
        
        System.out.println(name.charAt(0));

        // comparing 
        //String name2 = "thakur";
        //compareTo
        // if (name.compareTo(name2) == 0){
        //     System.out.println("strings are equal");
        // }else{
        //     System.out.println("not equal strings");
        // }

        // if (name.compareTo(name2) == 0){
        //     System.out.println("strings are equal");
        // }else if(name.compareTo(name2) > 0){
        //     System.out.println(name +" is greater than " + name2);
        // }else if(name.compareTo(name2) < 0){
        //     System.err.println(name +" is less than "+name2);
        // }else{
        //     System.out.println("not equal strings");
        // }
        
        // //equals
        // if (name.equals(name2)){
        //     System.out.println("strings are equal");
        // }else{
        //     System.out.println("not equal strings");
        // }

        // //substring 
        // System.out.println(fullName.substring(3));
        // System.out.println(fullName.substring(0, 9));
        // System.out.println(fullName.substring(5, fullName.length()));

        // parsing 
        String str = "123";
        int number = Integer.parseInt(str);
        System.out.println(number);

        //toString
        int numbers = 12345;
        String stri = Integer.toString(numbers);
        System.out.println(stri);


    }
    
}
