import java.util.*;

public class StringPrograms
{
   public static void main(String args[])
   {
      Scanner in = new Scanner(System.in);
      int choice = 0;

      do {
         System.out.println("\n------- String PROGRAMS -------");
         System.out.println("1. Find longest palindrome substring");
         System.out.println("2. Sort strings in alphabetical order");
         System.out.println("3. Reverse words longer than 3 letters");
         System.out.println("4. Exit");
         System.out.print("Enter choice: ");

         choice = in.nextInt();
         in.nextLine();
         switch(choice) {
            case 1:
               Palindrome(in);
               break;
            case 2:
               Sort(in);
               break;
            case 3:
               Reverse(in);
               break;
            case 4:
               System.out.println("EXITING...");
               break;
            default:
               System.out.println("Invalid Choice");
         }
      } while(choice != 4);
   }

   public static void Palindrome(Scanner in)
   {
      System.out.print("Enter a string: ");
      String str = in.nextLine();
      String longest = "";

      for (int i = 0; i < str.length(); i++) {
         for (int j = i + 1; j <= str.length(); j++) {
            String sub = str.substring(i, j);

            String reverseSub = "";
            for (int k = sub.length() - 1; k >= 0; k--) {
               reverseSub += sub.charAt(k);
            }

            if (sub.equals(reverseSub)) {
               if (sub.length() > longest.length()) {
                  longest = sub;
               }
            }
         }
      }
      System.out.println("Longest Palindrome: " + longest);
   }

   public static void Sort(Scanner in)
   {
      System.out.print("How many strings? ");
      int n = in.nextInt();
      in.nextLine();

      String arr[] = new String[n];
      System.out.println("Enter the strings:");
      for (int i = 0; i < n; i++) {
         arr[i] = in.nextLine();
      }

      for (int i = 0; i < n - 1; i++) {
         for (int j = 0; j < n - 1 - i; j++) {
            // compareToIgnoreCase returns > 0 if arr[j] belongs after arr[j+1]
            if (arr[j].compareToIgnoreCase(arr[j+1]) > 0) {
               String temp = arr[j];
               arr[j] = arr[j+1];
               arr[j+1] = temp;
            }
         }
      }

      System.out.println("\nSorted Strings:");
      for (int i = 0; i < n; i++) {
         System.out.println(arr[i]);
      }
   }


   public static void Reverse(Scanner in)
   {
      System.out.print("Enter a sentence: ");
      String sentence = in.nextLine();

      String words[] = sentence.split(" ");
      String result = "";

      for (int i = 0; i < words.length; i++) {
         String word = words[i];

         if (word.length() > 3) {
            String reversedWord = "";
            for (int k = word.length() - 1; k >= 0; k--) {
               reversedWord += word.charAt(k);
            }
            result += reversedWord + " ";
         } else {
            result += word + " ";
         }
      }

      System.out.println("Result: " + result.trim());
   }
}
