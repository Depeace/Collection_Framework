package LearnCollectionFramework.Java.Collection.Interface.Set;

import java.util.Objects;

public class Student {
    String name;
    int rollNo;

    public Student(String name, int rollNo) {
        this.name = name;
        this.rollNo = rollNo;
    }

    // Generate toString Method
    // Intellij has default option to generate
    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", rollNo=" + rollNo +
                '}';
    }


    // Generate equals and hashCode Method
    // Intellij has default option to generate
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return rollNo == student.rollNo;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(rollNo);  // This will not allow to add same rollno.
    }
}
