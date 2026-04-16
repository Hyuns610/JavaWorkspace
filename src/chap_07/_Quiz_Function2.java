package chap_07;
// 문제: 배열의 모든 요소의 합을 반환하는 함수 sumArray를 작성하세요.
public class _Quiz_Function2 {
  public static void main(String[] args) {
    int[] numbers = {1, 3, 7, 2, 5};
    System.out.printf("결과 : %d\n", Math.findMax(numbers)); // 7 출력
  }
}

class Math {
  static int findMax(int[] numbers) {
    int max = 0;
    for (int num : numbers) {
      if (num > max) {
        max = num;
      }
    }
    return max;
  }
}