package org.devworks.hashmap;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FirstNonRepeat {
  public static char firstNonRepeating(String string) {
    Map<Character, Integer> map = new HashMap<>();
    char[] chars = string.toCharArray();
    for (char c : chars) {
      map.put(new Character(c), map.getOrDefault(c, 0) + 1);
    }
    System.out.print(map);

    Character unique = null;
    for (Map.Entry entry : map.entrySet()) {
      if (entry.getValue().equals(1)) {
        unique = (char) entry.getKey();
      }
    }
    return unique;
  }

  public static void main(String[] args) {
    String s = "Hello world !!";

    //using stream
    Character result = s.chars().mapToObj(c -> (char)c).collect(
            Collectors.groupingBy(Function.identity(), LinkedHashMap::new,Collectors.counting())
    ).entrySet().stream().filter(entry -> entry.getValue() == 1).findFirst().get().getKey();
    System.out.println(result);

    System.out.print(firstNonRepeating(s));
  }
}
