package org.devworks.string;

import java.util.Arrays;

public class LongestCommonPrefix {
  public static void main(String[] args) {
    String[] strs = {"flower", "flow", "flight"};

    Arrays.sort(strs);
    String first = strs[0];
    String last = strs[strs.length - 1];

    int index = 0;
    while (index < first.length() && index < last.length()) {
      if (first.charAt(index) == last.charAt(index)) {
        index++;
      } else {
        break;
      }
    }

    System.out.print(first.substring(0, index));
  }
}
