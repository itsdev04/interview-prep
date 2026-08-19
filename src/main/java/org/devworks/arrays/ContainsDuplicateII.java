package org.devworks.arrays;

public class ContainsDuplicateII {
  public static boolean containsNearbyDuplicate(int[] nums, int x) {
    int i = 0;
    int j = 0;
    for (int k = 0; k < nums.length; k++) {
      if (nums[i] == nums[j] && i == j && Math.abs(i - j) <= x) {
        i++;
        j++;
        return true;
      }
    }
    return false;
  }

  public static void main(String[] args) {
    int[] nums = {1, 2, 3, 1, 2, 3};
    int k = 2;
    System.out.print(containsNearbyDuplicate(nums, k));
  }
}
