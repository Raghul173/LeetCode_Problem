import java.util.*;

public class Solution
{
   public int sum(int num1, int num2)
   {
      return num1 + num2;
   }

   public static void main(String[] args)
   {
      Scanner sc = new Scanner(System.in);

      System.out.print("Enter Number 1: ");
      int num1  = sc.nextInt();

      System.out.print("Ente Number 2: ");
      int num2 = sc.nextInt();

      Solution solver = new Solution();

      int answer = solver.sum(num1,num2);
      System.out.println("Sum of two numbers is: " + answer);
   }
}
