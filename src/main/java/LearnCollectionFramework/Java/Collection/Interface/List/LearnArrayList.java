package LearnCollectionFramework.Java.Collection.Interface.List;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class LearnArrayList {

    public static void main(String[] args) {
        ArrayList<String> studentName = new ArrayList<>();
        //This will create empty array
        //We can add name in the array and initially the size will be 10
        //size=n increase the array size automatically
        // n + n/2 +1 when the array reach to n and need to add or increase
        studentName.add("Ram");
        studentName.add("Shyam");
        studentName.add("Hari");
        studentName.add("Sam");
        System.out.println(studentName);

        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        System.out.println(list);
        list.add(4);  // This wil add 4 at the end of the list.
//-------------------------------------------------------------------------------//
        //Iterate Method
        for (int i = 0; i < list.size(); i++) {
            System.out.println("The element is " + list.get(i));
        }

        for (Integer element: list) {
            System.out.println("Foreach element is " + element);
        }

        Iterator<Integer> it   =list.iterator();
        while (it.hasNext())  {
            System.out.println("Iterator " + it.next());
        }
//----------------------------------------------------------------------------//
        list.add(1, 50);  // This will add 50 at index 1 in the list
        System.out.println(list);

        List<Integer> newList = new ArrayList<>();
        newList.add(150);
        newList.add(200);

        list.addAll(newList); // This will add all the elements in the list
        System.out.println(list);

        System.out.println(list.get(1));
        System.out.println(list.remove(1)); // This will remove the element from the index in the list.
        System.out.println(list);
        list.remove(Integer.valueOf(200));  // This will remove element if it's in the list
        System.out.println(list);

        list.set(2, 100);   // This will update the element in that index
        System.out.println(list);
        System.out.println(list.contains(200));  // This will check if the value of elements available or not
                                                 // Return True or False

       //list.clear(); // this will clear all the elements

    }
}
