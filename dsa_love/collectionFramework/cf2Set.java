package dsa_love.collectionFramework;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class cf2Set {
    public static void main(String[] args) {
        // lec 24
        // java set interface
        // parent - set
        // children - EnumSet, HashSet, LinkedHashSet,TreeSet
        // use - store unique elements

        // not ordered - hashset - O(1) for add/remove/contains
        // insertion ordered - linked hashset - O(1) for add , O(n) for remove
        // sorted - tree set (BST) - O(log n) for add/remove/contains

        Set<Integer> st = new HashSet<>();
        st.add(10);
        st.add(11);
        st.add(34);
        st.add(11);
        st.add(11);
        st.add(0);
        System.out.println(st);
        st.remove(34);
        System.out.println(st);

        Set<Integer> st2 = new HashSet<>();
        st2.add(1);
        st2.add(2);
        st2.add(3);
        st2.add(4);
        st2.add(10);
        st2.add(11);

        // union add all
        st.addAll(st2);
        System.out.println(st);

        // intersection retain all
        st.retainAll(st2);
        System.out.println(st);

        // difference remove all
        st.removeAll(st2);
        System.out.println(st);

        // subset
        System.out.println(st.containsAll(st2));

        // hashcode

        // linked hash set - order prserved
        Set<Integer> st3 = new LinkedHashSet<>();
        st3.add(40);
        st3.add(20);
        st3.add(30);
        st3.add(40);
        st3.add(30);
        st3.add(0);
        System.out.println(st3);
        st3.remove(40);
        System.out.println(st3);

        // tree set
        Set<Integer> st4 = new TreeSet<>();
        st4.add(66);
        st4.add(22);
        st4.add(33);
        st4.add(55);
        st4.add(44);
        st4.add(11);
        System.out.println(st4);
        st4.remove(44);
        System.out.println(st4);

        HashSet<student> set = new HashSet<>();
        set.add(new student(1, "vaishnavi"));
        set.add(new student(2, "Pratham"));
        set.add(new student(3, "Shreya "));
        set.add(new student(4, "Vishwas"));
        set.add(new student(1, "vaishnavi"));

        System.out.println(set);

    }

}
