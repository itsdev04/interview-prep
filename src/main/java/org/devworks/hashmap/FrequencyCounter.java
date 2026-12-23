package org.devworks.hashmap;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FrequencyCounter {
  public static void main(String[] args) {
    String s = "Hello world!!";
    char[] charArray = s.toCharArray();

    HashMap<Character, Integer> hashMap = new HashMap<Character, Integer>();

    for (int i = 0; i < charArray.length; i++) {
      char c = charArray[i];
      if (!hashMap.containsKey(c)) {
        hashMap.put(c, 1);
      } else {
        hashMap.put(c, hashMap.get(c) + 1);
      }
    }

    System.out.println(hashMap);

    //using stream
    s.chars().mapToObj(c->(char)c).collect(
            Collectors.groupingBy(Function.identity(), LinkedHashMap::new,Collectors.counting())
    ).entrySet().stream().forEach(entry -> System.out.println("Key "+entry.getKey()+"->"+"Value "+entry.getValue()));
  }
}
