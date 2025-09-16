package LearnCollectionFramework.Java.Collection.Class;

import java.util.*;

public class LearnCollectionClass {
    public static void main(String[] args) {
        // Min Max finding
         //

        List<Integer> list = new ArrayList<>();
        list.add(34);
        list.add(12);
        list.add(9);
        list.add(76);
        list.add(23);
        list.add(44);

        System.out.println("min element: " + Collections.min(list));
        System.out.println("min element: " + Collections.max(list));
        System.out.println(Collections.frequency(list, 9));

        Collections.sort(list);  // This will sort the element in the array
        System.out.println(list);

        Collections.sort(list, Comparator.reverseOrder());
        System.out.println(list);
    }
}
