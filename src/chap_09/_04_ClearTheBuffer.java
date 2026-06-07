package chap_09;

import java.util.InputMismatchException;
import java.util.Scanner;

public class _04_ClearTheBuffer {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int inputData;

    while(true) {
      System.out.print("숫자 입력 : ");

      try {
        /* inputData = sc.nextInt(); // nextInt()에 값을 입력 후 [엔터] 를 치면 [엔터] 가 공백문자로 남아 nextInt()에 계속 [엔터] 가 입력됨
        sc.nextLine();*/

        inputData = Integer.parseInt(sc.nextLine());

        System.out.println("입력 받은 정수 : " + inputData);
        break;
      }
      catch (InputMismatchException e) {
        sc.nextLine(); // 버퍼 메모리를 비우는 행동 (nextLine()에 [엔터] 가 남음)
        System.out.println("숫자를 제대로 입력해주세요.");
      }
    }
    System.out.print("문장 입력 : ");
    String str = sc.nextLine();
    System.out.println(str);

    sc.close();
  }
}
