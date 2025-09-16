package LearnCollectionFramework.Java.Collection.Class;

import java.util.Arrays;

public class LearnArrayClass {
    public static void main(String[] args) {
        // It works on Primitive array, not on array lists
         // Different operations can be done
        int[] numbers = {1,2,3,4,5,6,7,8,9,10};
        int index = Arrays.binarySearch(numbers, 4); //binarySearch can be used when array is already sort

        System.out.println("The index of element 4 in the array is " + index);
//_______________________________________________________________________//
        // If array has mix unsorted numbers
        Integer[] numb = {10, 13, 88, 22, 12, 45, 35, 56};
        Arrays.sort(numb); // If the elements in the array in not in order, sort is used
        Arrays.fill(numb, 12); // this will fill 12 in each index in the array

        for (int i : numb) {
            System.out.println(i + " ");
        }


    }

}
