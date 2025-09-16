package LearnCollectionFramework.Java.Collection.Interface.Set;

import java.util.HashSet;
import java.util.Set;

public class LearnHashSet {
    public static void main(String[] args) {
        // HashSet, LinkedHashSet, TreeSet follow the property of Set.
        // Duplicate elements are not allowed inside Set.
        // Elements will be only once, if you'll add then it won't be accepted.
/*        Set<Integer> set = new HashSet<>();

        set.add(10);
        set.add(20);
        set.add(30);
        set.add(40);
        set.add(50);
        set.add(60);

        System.out.println(set);
//*Note : the output will be in random order or sequence each time

        set.remove(30);
        System.out.println(set);

        System.out.println(set.contains(60));

        System.out.println(set.isEmpty());*/
//----------------------------------------------------------------------------------//
        Set<Student> studentSet = new HashSet<>();

        studentSet.add(new Student("Ram", 1));
        studentSet.add(new Student("Shyam", 2));
        studentSet.add(new Student("Hari", 3));
        studentSet.add(new Student("Krishna", 4));
        studentSet.add(new Student("Sam", 1));

        System.out.println(studentSet);

        Student s1 = new Student("Ramesh", 5);
        Student s2 = new Student("Anuj", 5);
        System.out.println(s1.equals(s2));


    }
}
