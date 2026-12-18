package collections;

import java.util.ArrayList;
import java.util.Collections;

public class ArrayMain {
    public static void main(String[] args) {
        ArrayList<String> students = new ArrayList<>();

        students.add("Rahul");
        students.add("Anjali");
        students.add("Vikram");
        students.add("Priya");
        students.add("Amit");
        System.out.println("Initial List: " + students);

        students.add(2, "Sneha");
        System.out.println("After Insertion at index 2: " + students);

        students.remove("Amit"); 
        students.remove(0);      
        System.out.println("After Deletions: " + students);

        String searchName = "Priya";
        if (students.contains(searchName)) {
            System.out.println("Search Result: " + searchName + " found at index " + students.indexOf(searchName));
        } else {
            System.out.println("Search Result: " + searchName + " not found.");
        }

        Collections.sort(students);
        System.out.println("After Sorting (Alphabetical): " + students);
    }
}
