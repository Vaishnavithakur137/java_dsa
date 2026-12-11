package dsa_love.string;

import java.util.Scanner;

//lec 14 
// string basics 

public class string {

    // a sequence of character is called as string

    public static void main(String[] args) {
        // create string using string literal
        String str = "love";
        System.out.println(str);

        // new key word
        String str2 = new String("vaishnavi");
        System.out.println(str2);

        // stack memory vs heap memory
        // there is string pool in heap memory
        // if multiple string have same literal it does not allot new memory instead it
        // refers to existing

        String firstName = "Vaishnavi";
        String lastName = "Thakur";
        System.out.println(firstName + " " + lastName);

        // get length of string
        System.out.println(firstName.length());

        // GET CHARATER AT SPECIFIC INDEX
        System.out.println(firstName.charAt(0));

        // string is immutable - cannot be changed

        firstName = "Ankita";
        System.out.println(firstName);

        // so what happens when i first create a string firstname = vasihnavi in string
        // pool in memory it is created
        // when we again assign it other name ankita it creates ankita in memory and now
        // firstname refers to ankita instead of vaishnavi
        // so literally string is not chnaged but the reference

        // study string builder

        String name1 = "Ankita";
        String name2 = "Ankita";

        // == -> checks reference if same object or not
        // do not use this in majority cases
        if (name1 == name2) {
            System.out.println("name1 and name2 are same object");
        }

        // .equals() -> checks content same or not
        // case sensitive
        if (name1.equals(name2)) {
            System.out.println("name1 and name2 are same");
        }

        // .equalsignorecase() -> checks content same or not (ignore case)
        String name3 = "ankita";
        if (name1.equalsIgnoreCase(name3)) {
            System.out.println("name1 and name3 are same");
        }

        // Scanner sc = new Scanner(System.in);
        // // next()-> space aate hi stop
        // // nextLine -> takes complete line as input

        // System.out.println("give input ");
        // String st1 = sc.next();
        // System.out.println(st1);

        // System.out.println("give input ");
        // String st2 = sc.nextLine();
        // System.out.println(st2);

        System.out.println(name1.substring(1));
        System.out.println(name1.substring(1, 3));

        // empty = length 0
        // blank either length 0 or whitespace
        String st3 = "";
        System.out.println("blank " + st3.isBlank());
        System.out.println("empty " + st3.isEmpty());

        String st4 = "  ";
        System.out.println("blank " + st4.isBlank());
        System.out.println("empty " + st4.isEmpty());

        // trim
        String st5 = "  vaishnavi  ";
        System.out.println("before trim " + st5.length());
        System.out.println("after trim " + st5.trim().length());

        // upppercase lower case
        System.out.println(firstName.toLowerCase());
        System.out.println(firstName.toUpperCase());

        // contains
        System.out.println(firstName.contains("Anki"));

        // value of
        int num = 5123;
        System.out.println(num + 1); // this prints addition

        String str6 = String.valueOf(num);
        str6 = str6 + 1;
        System.out.println(str6); // here it prints concatenate bc now it is string

        // char array from string
        char[] arr = firstName.toCharArray();
        System.out.println(arr);
        System.out.println(arr[0]);

        // starts with ends with
        System.out.println(firstName.startsWith("Anki"));
        System.out.println(firstName.endsWith("ta"));

        // split
        String fruits = "apple,banana,mango";
        String[] arr2 = fruits.split(",");
        System.out.println(arr2[0]);
        System.out.println(arr2[1]);
        System.out.println(arr2[2]);

        // replace
        System.out.println(firstName.replace('n', 'm'));
    }
}
