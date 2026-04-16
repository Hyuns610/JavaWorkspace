package chap_07;

import java.util.Scanner;

public class _Quiz_Scanner {
  public static void main(String[] args) {
    /*Scanner sc = new Scanner(System.in);
    long a = sc.nextLong();
    long b = sc.nextLong();
    long c = sc.nextLong();

    System.out.println(a+b+c);

    sc.close();*/

    Scanner sc = new Scanner(System.in);
    String[] strBits = sc.nextLine().split(" ");

    long sum = 0;
    for(String bit : strBits) {
      sum += Long.parseLong(bit);
    }

    System.out.println(sum);

    sc.close();
  }
}
