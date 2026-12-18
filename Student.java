import java.util.*;

public class Student {
public static void main(String[] args) {
Scanner scanner = new Scanner(System.in);

System.out.print("Enter the number of students: ");
int n = scanner.nextInt();
scanner.nextLine();

String[] ids = new String[n];
String[] names = new String[n];
String[] statuses = new String[n];

for (int i = 0; i < n; i++) {
    System.out.println("\n--- Student " + (i + 1) + " ---");
    System.out.print("Enter data (roll,name,status): ");
    String input = scanner.nextLine();

    StringTokenizer details = new StringTokenizer(input, ",");

    if (details.countTokens() == 3) {
        ids[i] = details.nextToken().trim();
        names[i] = details.nextToken().trim();
        statuses[i] = details.nextToken().trim();
    } else {
        System.out.println("Wrong format");

    }
}

scanner.close();

System.out.println("\n--- FINAL ATTENDANCE DETAILS ---");
for (int i = 0; i < n; i++) {
    System.out.println("Roll: " + ids[i] + " | Name: " + names[i] + " | Status: " + statuses[i]);
}

}

}
