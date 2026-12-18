import java.util.*;
public class Looping
{
   public static void main(String args[])
   {
      Scanner in =new Scanner(System.in);
      int choice;
      do
      {

         System.out.println("\n-----LOOPING PROGRAMS-----\n1.Factorial \n2.Sum of digits\n3.Palindrome\n4.Patter 1\n5.Pattern 2\n6.Exit");
         choice=in.nextInt();
         switch(choice)
         {
            case 1:
               Factorial(in);
               break;
            case 2:
               SumOfDigits(in);
               break;
            case 3:
               Palindrome(in);
               break;
            case 4:
               Pattern1(in);
               break;
            case 5:
               Pattern2(in);
               break;
            case 6:
               System.out.println("EXITING FROM Looping");
               break;
            default:
               System.out.println("Invalid Choice");
         }
      }while(choice!=6);
   }
   public static void Factorial(Scanner in)
   {
      System.out.println("----Factorial----");
      int n,i=1,fact=1;
      System.out.println("Enter a number for which factorial to be calculated:");
      n=in.nextInt();
      while(i<=n)
      {
         fact=fact*i;
         i++;
      }
      System.out.println("Factorial of "+n+"="+fact);
   }
   public static void SumOfDigits(Scanner in)
   {
      System.out.println("----Sum of Digits----");
      int n,sum=0,rem,ori;
      System.out.println("Enter a number for which digits to be calculated:");
      n=in.nextInt();
      ori=n;
      while(n>0)
      {
         rem=n%10;
         sum=sum+rem;
         n=n/10;
      }
      System.out.println("Sum of digits of "+ori+"="+sum);
   }
   public static void Palindrome(Scanner in)
   {
      System.out.println("----Palindrome Check----");
      int n,s=0,rem,ori;
      System.out.println("Enter a number for which palindrome to be checked:");
      n=in.nextInt();
      ori=n;
      while(n>0)
      {
         rem=n%10;
         s=(s*10)+rem;
         n=n/10;
      }
      n=ori;
      if(s==ori)
         System.out.println(n+" is Palindrome");

      else
         System.out.println(n+" is Not Palindrome");

   }
   public static void Pattern1(Scanner in)
   {
      System.out.println("----Pattern 1----");
      int n;
      System.out.println("Enter number of rows:");
      n=in.nextInt();
      for(int i=1;i<=n;i++)
      {
         for(int j=1;j<=i;j++)
         {
            System.out.print(j);
         }
         System.out.println();
      }
   }
   public static void Pattern2(Scanner in)
   {
      System.out.println("----Pattern 2----");
      int n;
      System.out.println("Enter number of rows:");
      n=in.nextInt();
      for(int i=n;i>=1;i--)
      {
         for(int j=1;j<=i;j++)
         {
            System.out.print(j);
         }
         System.out.println();
      }
   }
}
