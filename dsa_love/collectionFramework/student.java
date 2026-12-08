package dsa_love.collectionFramework;

import java.util.Objects;

//for cf2set.java
public class student {

    public int rollNum;
    public String name;

    public student(int rollNum, String name) {
        this.rollNum = rollNum;
        this.name = name;
    }

    public String toString() {

        return "" + this.rollNum + ", " + this.name + "";
    }

    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null || getClass() != obj.getClass())
            return false;
        student other = (student) obj;
        return rollNum == other.rollNum && Objects.equals(name, other.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(rollNum, name);
    }

}

// for cf3comparator.java
// public class student implements Comparable<student> {
// String name;
// int age;
// int weight;

// public student(String name, int age, int weight) {
// this.name = name;
// this.age = age;
// this.weight = weight;
// }

// public String getName() {
// return this.name;
// }

// public int getAge() {
// return this.age;
// }

// public int getWeight() {
// return this.weight;
// }

// public void setAge(int age) {
// this.age = age;
// }

// public void setWeight(int weight) {
// this.weight = weight;
// }

// public void setName(String name) {
// this.name = name;
// }

// public String toString() {
// return "name : " + name + " age : " + age + " weight : " + weight;

// }

// @Override
// public int compareTo(student that) {
// // this method is called for current object
// // we will define sroting logic here
// // sort basis on age
// if (this.age == that.age) {
// return this.name.compareTo(that.name);
// }
// return this.age - that.age;
// }

// }
