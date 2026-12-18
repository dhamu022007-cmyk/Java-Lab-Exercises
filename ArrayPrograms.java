import java.util.*;

public class ArrayPrograms {
   public static void main(String args[]) {
      Scanner in = new Scanner(System.in);
      int choice;
      do {
         System.out.println("\n-------Array PROGRAMS-------\n1. To find Sum and Average for n numbers\n2. To display Duplicate elements in array\n3. To rotate Matrix into 90 deg\n4. Exit\n");
         System.out.print("Enter your choice: ");

         choice = in.nextInt();

         switch(choice) {
            case 1:
               Sum(in);
               break;
            case 2:
               Duplicate(in);
               break;
            case 3:
               Matrix(in);
               break;
            case 4:
               System.out.println("------EXITING FROM ARRAY PROGRAMS------");
               break;
            default:
               System.out.println("Invalid Choice");
         }
      } while(choice != 4);

   }

   public static void Sum(Scanner in) {
      System.out.print("Enter no.of.elements: ");
      int n = in.nextInt();
      int arr[] = new int[n];

      int sum = 0;
      System.out.println("Enter " + n + " elements:");
      for(int i = 0; i < n; i++) {
         arr[i] = in.nextInt();
         sum += arr[i];
      }

      double average = (double) sum / n;
      System.out.println("\n\n----Array Display----\n\n");
      System.out.println("\n\nYour Array:"+Arrays.toString(arr));
      System.out.println("Sum = " + sum);
      System.out.println("Average = " + average);
   }

   public static void Duplicate(Scanner in) {
      System.out.print("Enter no.of.elements: ");
      int n = in.nextInt();
      int arr[] = new int[n];

      System.out.println("Enter array elements:");
      for(int i = 0; i < n; i++) {
         arr[i] = in.nextInt();
      }

      System.out.print("Duplicate elements: ");
      boolean foundDuplicate = false;

      for(int i = 0; i < n; i++) {
         for(int j = i + 1; j < n; j++) {
            if(arr[i] == arr[j]) {
               boolean alreadyPrinted = false;
               for(int k = 0; k < i; k++) {
                  if(arr[k] == arr[i]) {
                     alreadyPrinted = true;
                     break;
                  }
               }
               if(!alreadyPrinted) {
                  System.out.print(arr[i] + " ");
                  foundDuplicate = true;
               }
               break;
            }
         }
      }
      if(!foundDuplicate) {
         System.out.print("None");
      }
      System.out.println();
   }

   public static void Matrix(Scanner in) {
      System.out.print("Enter matrix size (N for NxN): ");
      int n = in.nextInt();
      int mat[][] = new int[n][n];

      System.out.println("Enter matrix elements row by row:");
      for(int i = 0; i < n; i++) {
         for(int j = 0; j < n; j++) {
            mat[i][j] = in.nextInt();
         }
      }

      for(int i = 0; i < n; i++) {
         for(int j = i + 1; j < n; j++) {
            int temp = mat[i][j];
            mat[i][j] = mat[j][i];
            mat[j][i] = temp;
         }
      }

      for(int i = 0; i < n; i++) {
         int low = 0, high = n - 1;
         while(low < high) {
            int temp = mat[i][low];
            mat[i][low] = mat[i][high];
            mat[i][high] = temp;
            low++;
            high--;
         }
      }

      System.out.println("Matrix after 90 degree clockwise rotation:");
      for(int i = 0; i < n; i++) {
         for(int j = 0; j < n; j++) {
            System.out.print(mat[i][j] + " ");
         }
         System.out.println();
      }
   }
}
