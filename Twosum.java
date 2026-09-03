import java.util.*;

public class Twosum
{
   public int[] twosum(int[] nums,int target)
   {
      for(int i = 0; i < nums.length - 1; i++)
      {
	 for(int j = + 1; j < nums.length; j++)
	 {
	    if(nums[i] + nums[j] == target)
	    {
	       return new int[] {i,j};
	    }
	 }
      }
      return new int[] {};
   }

   public static void main(String[] args)
   {
      Scanner sc = new Scanner(System.in);

      System.out.println("Enter the number of elements in the array: ");
      int n = sc.nextInt();

      int[] nums = new int[n];

      System.out.println("Enter the target element: ");
      int target = sc.nextInt();

      System.out.println("Enter " + n + " numbers: ");
      for(int i = 0; i < n; i++)
      {
	 nums[i] = sc.nextInt();
      }

      Twosum solver = new Twosum();
      int[] result = solver.twosum(nums,target);

      if(result.length == 2)
      {
	 int idx1 = result[0];
	 int idx2 = result[1];

	 int val1 = nums[idx1];
	 int val2 = nums[idx2];

	 System.out.println("\n----------Solution Found-----------\n");
	 System.out.println("First Element -> Index: " + idx1 + ", Value: " + val1);
	 System.out.println("Second Element -> Index: " + idx2 + ", Value: " + val2);
	 System.out.println("Verification -> " + val1 + " + " + val2 + " = " + target);
      }
      else
      {
	 System.out.println("No two elements can sum up to get the target element.\n");
      }

      sc.close();
   }
}
