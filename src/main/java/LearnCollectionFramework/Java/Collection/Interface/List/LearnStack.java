package LearnCollectionFramework.Java.Collection.Interface.List;

import java.util.Stack;

public class LearnStack {
    public static void main(String[] args) {
        // element will be added on top
        // top element will be removed first
        // eg. stack of book
        // "push" keyword is used to add elements

        Stack<String> books = new Stack<>();
        books.push("Java");
        books.push("C++");
        books.push("Python");
        books.push("PHP");
        books.push("Computer");

        System.out.println("Stack: " + books);
        System.out.println(books.peek());  //This will show which element is on top

        books.pop();  // This will remove the element from top
        System.out.println("Stack: " + books);
    }
}
