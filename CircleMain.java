import java.util.*;

/**
 * Circle Class
 * @author Dhamodhar Prasanna
 * @version 1.0
 * @since 13-08-2026
 */
class Circle
{
   double radius;
   Circle(double r)
   {
      radius=r;
   }
   static void perimeter(double radius)
   {
      double perimeter=2*Math.PI*radius;
      System.out.printf("\nPerimeter: %.2f",perimeter);
   }
   void area()
   {
      double area=Math.PI*radius*radius;
      System.out.printf("\nArea: %.2f",area);
   }
}
public class CircleMain
{
   public static void main(String [] args)
   {
      double r;
      Scanner in=new Scanner(System.in);
      System.out.println("\nEnter Radius to calculate Area and Perimeter:");
      r=in.nextDouble();
      Circle c=new Circle(r);
      Circle.perimeter(c.radius);
      c.area();
   }
}
