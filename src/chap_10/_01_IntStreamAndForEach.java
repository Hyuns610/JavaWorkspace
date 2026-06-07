package chap_10;

import java.sql.SQLOutput;
import java.util.stream.IntStream;

public class _01_IntStreamAndForEach {
  public static void main(String[] args) {
    // 일반 방식
    for(int i = 1; i<= 10; i++) {
      System.out.printf("%d ", i);
    }

    System.out.println();

    // 스트림 방식 v1
    IntStream.range(1, 11)
        .forEach(i -> System.out.printf("%d ", i));

    System.out.println();

    // 스트림 방식 v2
    IntStream.rangeClosed(1, 10)
        .forEach(i -> System.out.printf("%d ", i));

    System.out.println();

    // 스트림 방식 v3
    IntStream.rangeClosed(1, 10)
        .forEach(System.out::println); // 메서드 참조 문법

  }
}
