package org.devworks.arrays;

public class ArithmeticNumber {
  public static void main(String[] args) {
    int a = 13680;
    int b = 23796;
    int c = 12;
    System.out.print(inSequence(a, b, c));
  }

  static int inSequence(int a, int b, int c) {
    boolean res = false;
    if (c == 0) res = a == b;
    res = (b - a) % c == 0 && (b - a) / c >= 0;
    return res == true ? 1 : 0;
  }
}
