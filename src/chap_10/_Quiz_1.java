package chap_10;

import java.util.Scanner;

public class _Quiz_1 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    int n = sc.nextInt();

    sc.nextLine();

    for(int i = 1; i <= n; i++) {
      String str = sc.nextLine();
      System.out.println(filter(str));
    }

    sc.close();
  }

  static int filter(String str) {
    int count = 0;
    int initCount = 1;
    for(int i = 0; i < str.length(); i++) {
      char ch = str.charAt(i);
      if(ch == 'O') {
        count += initCount;
        initCount++;
      } else {
        initCount = 1;
      }
    }
    return count;
  }
}