package LearnCollectionFramework.Java.Collection.Interface.Set;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class LearnLinkedHashSet {
    public static void main(String[] args) {
        // HashSet, LinkedHashSet, TreeSet follow the property of Set.
        // Duplicate elements are not allowed inside Set.
        // Elements will be only once, if you'll add then it won't be accepted.
        Set<Integer> set = new LinkedHashSet<>();

        set.add(10);
        set.add(20);
        set.add(30);
        set.add(40);
        set.add(50);
        set.add(60);

        System.out.println(set);
//*Note : the output will be in same order as input given each time

        set.remove(30);
        System.out.println(set);

        System.out.println(set.contains(60));

        System.out.println(set.isEmpty());

    }
}
