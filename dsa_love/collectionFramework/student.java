package dsa_love.collectionFramework;

import java.util.Objects;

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
