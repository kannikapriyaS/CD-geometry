//Write a Java Program to check whether a triangle is equilateral, isosceles, or scalene.
import java.util.Scanner;
public class Main{
    public static void main (String[] args) {
         Scanner sc=new Scanner ( System.in );
          int a = sc.nextInt();
          int b = sc.nextInt();
          int c = sc.nextInt();
          if(a*a + b*b == c*c|| b*b + c*c == a*a ||  a*a + c*c == b*b){
              System.out.println("right-angled triangle");
          }
          
          else{
              System.out.println("not an right right-angled");
          }
    }
}