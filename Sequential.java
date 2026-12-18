import java.util.*;
public class Sequential
{
   public static void main(String args[])
   {
      Scanner in=new Scanner(System.in);
      int choice;
      do
      {
         System.out.println("\n-------SEQUENTIAL PROGRAMS-------\n\n1.Finding the Area of Square and Rectangle \n 2.Swaping of Two numbers \n 3.Minutes to seconds conversion \n 4.Displaying Balance after Withdrawl\n 5.String Concatenation\n6.Exit\n");
         choice=in.nextInt();
         switch(choice)
         {
            case 1:
               AreaShape(in);
               break;
            case 2:
               Swap(in);
               break;
            case 3:
               Minutes(in);
               break;
            case 4:
               Balance(in);
               break;
            case 5:
               Concatenation(in);
               break;
            case 6:
               System.out.println("EXITING FROM SEQUENTIAL");
               break;
            default:
               System.out.println("Invalid Choice");
         }
      }while(choice!=6);
   }
   public static void AreaShape(Scanner in)
   {
      double length,breadth,side,area1,area2;
      System.out.println("Enter Length and Breadth of Rectangle in meters");
      length=in.nextDouble();
      breadth=in.nextDouble();
      System.out.println("Enter a Side of Square meters");
      side=in.nextDouble();
      area1=side*side;
      area2=length*breadth;
      System.out.println("Area of Square:"+area1+"sq.mts");
      System.out.println("Area of Rectangle:"+area2+"sq.mts");
   }
   public static void Swap(Scanner in)
   {
      int a,b,temp;
      System.out.println("Enter Two numbers for Swap");
      a=in.nextInt();
      b=in.nextInt();
      System.out.println("Before Swap A="+a+",B="+b);
      temp=a;
      a=b;
      b=temp;
      System.out.println("After Swap A="+a+",B="+b);
   }
    public static void Minutes(Scanner in)
   {
      int min,sec;
      System.out.println("Enter Minutes:");
      min=in.nextInt();
      sec=min*60;
      System.out.println("Minutes in Sec:"+sec+"s");
   }
   public static void Balance(Scanner in)
   {
      float bal,wid;
      System.out.println("Enter the Current Balance:Rs.");
      bal=in.nextFloat();
      System.out.println("Enter the amount to be withdraw which must be lower than balance:Rs.");
      wid=in.nextFloat();
      bal=bal-wid;
      System.out.println("Balance after withdraw:Rs. "+bal);
   }
   public static void Concatenation(Scanner in)
   {
      String str1,str2;
      System.out.println("Enter two strings:");
      str1=in.next();
      str2=in.next();
      System.out.println("After Concatenation:"+str1+str2);
   }
}
