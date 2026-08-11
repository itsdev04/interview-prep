package org.devworks.arrays;


import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class MedianTwoSortedArrays {
  public static void findMedianSortedArrays(int[] nums1, int[] nums2) {
    int m = nums1.length;
    int n = nums2.length;
    int[] arr = new int[m + n];

    int i = 0, j = 0, k = 0;

    // Main merge loop
    while (i < m && j < n) {
      if (nums1[i] < nums2[j]) {
        arr[k++] = nums1[i++];
      } else {
        arr[k++] = nums2[j++];
      }
    }

    // Bug 1 Fix: Copy remaining elements while properly incrementing k
    while (i < m) {
      arr[k++] = nums1[i++];
    }
    while (j < n) {
      arr[k++] = nums2[j++];
    }

    List<Integer> collect = Arrays.stream(arr)
            .mapToObj(Integer::valueOf)
            .collect(Collectors.toList());

    System.out.println("Merged Array: " + collect);

    double median = 0.0; // Changed to double to catch fractions

    // Printing median
    if (collect.size() % 2 != 0) {
      System.out.println("Odd length scenario length " + arr.length);
      // Bug 2 Fix: Extract value at index length / 2
      median = collect.get(arr.length / 2);
    } else {
      System.out.println("Even length scenario length " + arr.length);
      int a = (arr.length / 2) - 1;
      int b = a + 1;

//      System.out.println("Index1 value " + collect.get(a));
//      System.out.println("Index2 value " + collect.get(b));

      // Bug 3 Fix: Cast to double to prevent integer truncation
      median = (double) (collect.get(a) + collect.get(b)) / 2.0;
    }

    //System.out.println("Median: " + median);
  }
  public static void main(String[] args) {
    int[] nums1 = {1, 2}, nums2 = {3, 4};
    findMedianSortedArrays(nums1, nums2);
  }
}
