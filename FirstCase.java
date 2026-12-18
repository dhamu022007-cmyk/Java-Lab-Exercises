import java.util.Scanner;

public class FirstCase {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter a line of text: ");
        String str = in.nextLine();
        String [] words=str.split(" ");
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < words.length; i++) {
            String word = words[i];
            String caps = Character.toUpperCase(word.charAt(0)) + word.substring(1);
            result.append(caps).append(" ");
        }
        System.out.println("Result: " + result.toString());
    }
}
