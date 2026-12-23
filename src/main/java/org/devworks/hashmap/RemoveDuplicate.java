package org.devworks.hashmap;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class RemoveDuplicate {

  private static String removeDuplicate(String s) {

    Map<Character, Integer> map = new LinkedHashMap<>();
    char[] chars = s.toCharArray();

    for (int i = 0; i < s.length(); i++) {
      if (!map.containsKey(chars[i])) {
        map.put(chars[i], map.getOrDefault(chars[i], 0) + 1);
      }
    }

    String unique = "";
    for (Map.Entry<Character, Integer> entry : map.entrySet()) {
      if (entry.getValue() == 1) {
        unique = unique + entry.getKey();
      }
    }
    return unique;
  }

  public static void main(String[] args) {
    String s = "madam";

    //using stream
    System.out.print("using stream api\n");
    s.chars().mapToObj(c->(char)c).collect(
            Collectors.groupingBy(Function.identity(),LinkedHashMap::new,Collectors.counting())
    ).entrySet().stream().filter(entry -> entry.getValue()==1).forEach(entry -> System.out.println(entry.getKey()));

    System.out.println(removeDuplicate(s));
  }
}
