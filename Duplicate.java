import java.util.*;

public class Duplicate
{
   public static void main(String[] args)
   {
      Scanner sc = new Scanner(System.in);

      System.out.println("Enter the number of elements in the array: ");
      int n = sc.nextInt();

      int[] arr = new int[n];

      System.out.println("Enter " + n + " elements: ");
      for(int i = 0; i < n; i++)
      {
         arr[i] = sc.nextInt();
      }

      Arrays.sort(arr);

      boolean hasDuplicate = false;

      for(int i = 0; i < n - 1; i++)
      {
         if(arr[i] == arr[i + 1])
         {
            hasDuplicate = true;
            break; 
         }
      }

      if(hasDuplicate)
      {
         System.out.println("True");
      }
      else
      {
         System.out.println("False");
      }

      sc.close();
   }
}
