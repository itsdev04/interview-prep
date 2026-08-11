package org.devworks.stream;

import java.util.*;
import java.util.stream.Collectors;

public class ReverseWord {
  public static void main(String[] args) {
    String input = "Java Streams are incredibly powerful";

    String reversed =
        Arrays.stream(input.split("\\s+"))
            .collect(
                Collectors.collectingAndThen(
                    Collectors.toCollection(LinkedList::new),
                    list -> {
                      java.util.Collections.reverse(list);
                      return list.stream();
                    }))
            .collect(Collectors.joining(" "));
    System.out.print(reversed);
  }
}
