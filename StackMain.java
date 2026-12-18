package collections;


import java.util.*;

public class StackMain {
    public static void main(String[] args) {
        Stack<String> languages = new Stack<>();

        languages.push("Java");
        languages.push("Python");
        languages.push("C++");
        languages.push("JavaScript");
        languages.push("Julia");
        System.out.println("Current Stack: " + languages);

        String topElement = languages.peek();
        System.out.println("Top element (Peek): " + topElement);

        String popped1 = languages.pop(); 
        System.out.println("Popped element: " + popped1);
        
        String popped2 = languages.pop(); 
        System.out.println("Popped element: " + popped2);

        System.out.println("Final Stack state: " + languages);
    }
}
