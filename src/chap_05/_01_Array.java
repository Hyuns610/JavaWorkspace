package chap_05;

import java.util.Arrays;

public class _01_Array {
  public static void main(String[] args) {
    // 배열 : 같은 자료형의 값 여러 개를 저장하는 연속된 공간
    // 모든 객체는 Heap 메모리 공간에서 생성된다
    // 변수는 Stack 메모리 공간에서 생성된다
    // 메모리
    // Heap (객체)
    // Stack (변수)
    // 객체에는 주소값이 있다
    // 객체는 변수에 들어갈 수 없다
    // 변수에는 객체 주소값을 담는다
    // 주소값으로 변수와 객체 연결

    int[] arr = new int[3];
    System.out.println(arr);
    int[] arr2 = arr; // 객체 공유
    System.out.println(arr2);

    arr2[2] = 50;
    System.out.println(arr[2]);
    System.out.println(Arrays.toString(arr));

    String coffeeRoss = "아메리카노";
    String coffeeRachel = "카페모카";
    String coffeeChandler = "라떼";
    String coffeeMonica = "카푸치노";

    System.out.println(coffeeRoss + " 하나"); // 아메리카노 하나
    System.out.println(coffeeRachel + " 하나");
    System.out.println(coffeeChandler + " 하나");
    System.out.println(coffeeMonica + " 하나");
    System.out.println("주세요");

    // 배열 선언 첫 번째 방법
    // String[] coffees = new String[4];

    // 두 번째 방법
    // String coffees[] = new String[4];
    // coffees[0] = "아메리카노"; // 0 부터 시작
    // coffees[1] = "카페모카";
    // coffees[2] = "라떼";
    // coffees[3] = "카푸치노";

    // 세 번째 방법
    // String[] coffees = new String[] { "아메키라노", "카페모카", "라떼", "카푸치노" };

    // 네 번째 방법
    String[] coffees = { "아메키라노", "카페모카", "라떼", "카푸치노" };

    System.out.println("-------------------------------");

    // 커피 주문
    System.out.println(coffees[0] + " 하나"); // 아메리카노 하나
    System.out.println(coffees[1] + " 하나"); // 카페모카 하나
    coffees[2] = "에스프레소";
    System.out.println(coffees[2] + " 하나");
    System.out.println(coffees[3] + " 하나");
    System.out.println("주세요");

    // 다른 자료형?
    int[] i = new int[3];
    i[0] = 1;
    i[1] = 2;
    i[2] = 3;
    double[] d = new double[] {10.0, 11.2, 13.5};
    boolean[] b = {true, true, false};
  }
}
