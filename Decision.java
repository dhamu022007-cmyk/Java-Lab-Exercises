import java.util.*;
public class Decision
{
   public static void main(String args[])
   {
      Scanner in =new Scanner(System.in);
      int choice;
      do
      {
         System.out.println("\n--------DECISION PROGRAMS------\n1.To check the eligiblity age for Marriage \n2.To find Greatest Among three Numbers\n3.EB bill calculation\n4.To check Divisiblity by 5 and 7\n5.Word check\n6.Exit");
         choice=in.nextInt();
         switch(choice)
         {
            case 1:
               Eligiblity(in);
               break;
            case 2:
               Greatest(in);
               break;
            case 3:
               Bill(in);
               break;
            case 4:
               Check(in);
               break;
            case 5:
               Apple(in);
               break;
            case 6:
               System.out.println("EXITING FROM DECISION");
               break;
            default:
               System.out.println("Invalid Choice");
         }
      }while(choice!=6);
   }
   public static void Eligiblity(Scanner in)
   {
      int MAge,FAge;
      System.out.println("Enter the age of Male and Female:");
      MAge=in.nextInt();
      FAge=in.nextInt();
      if(MAge>=21 && FAge>=18)
         System.out.println("Both are Eligible");
      else if(MAge>=21)
      {
         System.out.println("Only Male is Eligible");
      }
      else if(FAge>=18)
      {
         System.out.println("Only Female is Eligible");
      }
      else
      {
         System.out.println("Both are not Eligible");
      }
   }
   public static void Greatest(Scanner in)
   {
      int a,b,c;
      System.out.println("Enter three numbers to find the Greatest:");
      a=in.nextInt();
      b=in.nextInt();
      c=in.nextInt();
      if(a>b&&a>c)
      {

         System.out.println("Greatest is:"+a);
      }
      else if(b>c)
      {
         System.out.println("Greatest is:"+b);
      }
      else
      {

         System.out.println("Greatestn is:"+c);
      }
   }
   public static void Bill(Scanner in)
   {
      float units,bill;
      System.out.println("Enter Units:");
      units=in.nextFloat();
      if(units>=0&&units<=100)
      {
         bill=0;
         System.out.println("Bill:"+bill);
      }
      else if(units>100 && units<=200)
      {
         bill=(units-100)*5;
         System.out.println("Bill:"+bill);
      }
      else if(units>200)
      {
         bill=(units-200)*10+500;
         System.out.println("Bill:"+bill);
      }
      else
      {
         System.out.println("Invalid units");
      }
   }
   public static void Check(Scanner in)
   {
      int n;
      System.out.println("Enter a number to check it is divisible by 7 and 5:");
      n=in.nextInt();
      if(n%5==0&&n%7==0)
         System.out.println("Yes,it is divisible by both 5 and 7");
      else
         System.out.println("No,it is not divisible by both 5 and 7");
   }
   public static void Apple(Scanner in)
   {
      String word;
      System.out.println("Enter a Word to check whether it is Apple or not:");
      word=in.next();
      if(word.equalsIgnoreCase("apple"))
         System.out.println("Yes,it is apple");
      else
         System.out.println("No,it is not apple");
   }
}
