package collections;


import java.util.LinkedList;

public class ListMain
{
    public static void main(String[] args) {
        LinkedList<String> fruits = new LinkedList<>();

        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Mango");
        fruits.add("Orange");
        fruits.add("Grapes");
        System.out.println("Initial Fruits: " + fruits);

        fruits.addFirst("Strawberry");
        fruits.addLast("Pineapple");
        System.out.println("After First/Last Insertions: " + fruits);

        fruits.remove("Banana"); 
        fruits.removeFirst();     
        fruits.removeLast();      
        System.out.println("After Deletions: " + fruits);

        String targetFruit = "Mango";
        if (fruits.contains(targetFruit)) {
            System.out.println("Search Result: " + targetFruit + " is in the list!");
        } else {
            System.out.println("Search Result: " + targetFruit + " is not in the list.");
        }
    }
}
