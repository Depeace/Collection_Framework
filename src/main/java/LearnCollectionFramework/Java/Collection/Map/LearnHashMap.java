package LearnCollectionFramework.Java.Collection.Map;

import java.util.HashMap;
import java.util.Map;

public class LearnHashMap {
    public static void main(String[] args) {
        // Can store key value pair in it
        // The Keys are always unique
        // Values maybe or may not be unique
        // If keys are same and new value will be override

        Map<String, Integer> numbers = new HashMap<>();

        numbers.put("One", 1);
        numbers.put("Two", 2);
        numbers.put("Three", 3);
        numbers.put("Four", 4);
        numbers.put("Five", 5);

        System.out.println(numbers);

        //________________________________________________________________________//
        // In order to get the value override we can use :
/*        if(!numbers.containsKey("Two")) {
            numbers.put("Two", 23);
        }*/
        // Or Can be written below
        numbers.putIfAbsent("Two", 23);

        System.out.println(numbers);

        //Iterate
        // It returns the entry set inside it
        // Can Iterate inside every entry
        for (Map.Entry<String, Integer> e: numbers.entrySet()){
            System.out.println(e);

            System.out.println(e.getValue());
            System.out.println(e.getKey());
        }

        // Only returns key's set
        for (String key: numbers.keySet()){
            System.out.println(key);
        }
        // Only returns value set
        for (Integer value: numbers.values()){
            System.out.println(value);
        }

    }

}
