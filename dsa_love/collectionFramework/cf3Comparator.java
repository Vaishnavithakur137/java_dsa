package dsa_love.collectionFramework;

import java.util.ArrayList;
import java.util.Collections;
// import java.util.Comparator;
import java.util.List;

public class cf3Comparator {
    // lec25
    // comparator , comparable interface|

    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(100);
        list.add(20);
        list.add(50);
        System.out.println(list);

        Collections.sort(list);
        System.out.println(list);

        // // custome data // comparable
        // List<student> students = new ArrayList<>();
        // students.add(new student("vaishnavi", 12, 45));
        // students.add(new student("aaryan", 12, 50));
        // students.add(new student("meenal", 12, 30));
        // students.add(new student("rohit", 15, 20));

        // System.out.println(students);
        // System.out.println("size : " + students.size());

        // Collections.sort(students);
        // System.out.println(students);

        // // comparator
        // Collections.sort(students, new Comparator<student>() {
        // public int compare(student s1, student s2) {
        // return s1.weight - s2.weight;

        // }
        // });

        // System.out.println(students);

    }

}
