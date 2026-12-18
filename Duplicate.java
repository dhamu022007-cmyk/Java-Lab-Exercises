import java.util.*;

public class Duplicate{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter no.of.elements: ");
        int n = in.nextInt();
        int arr[] = new int[n];

        System.out.println("Enter array elements:");
        for(int i = 0; i < n; i++) {
            arr[i] = in.nextInt();
        }

        System.out.print("Array without duplicates: ");

        for(int i = 0; i < n; i++) {
            boolean isDuplicate = false;

            for(int j= 0; j< i; j++) {
                if(arr[j] == arr[i]) {
                    isDuplicate = true;
                    break;
                }
            }

            if(!isDuplicate) {
                System.out.print(arr[i] + " ");
            }
        }
        System.out.println();

        in.close();
    }
}
