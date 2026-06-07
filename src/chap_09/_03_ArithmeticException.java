package chap_09;

import javax.management.RuntimeOperationsException;

public class _03_ArithmeticException {
  public static void main(String[] args) {
    try { // 성공시 실행되는 코드
      calculateDutchPay(50000, 0);
    } catch (더치페이_인원수가_0명_이하인_Exception e) { // 특정 수를 0으로 나누었을 때 에러가 발생
      System.out.println("더치페이 인원은 최소 1명 이상이어야 합니다.");
    }
  }

  static void calculateDutchPay(int totalAmount, int peopleCount) {
    if(peopleCount <= 0) {
      // 0으로 나누었을 때 시스템이 터지기 전에, 입력값이 이상하다는 것을 적극 신고
      throw new 더치페이_인원수가_0명_이하인_Exception();
    }

    // ArithmeticException : / by zero 발생
    // IllegalArgumentException() : 시스템이 멈추기 전 에러 차단
    int amountPerPerson = totalAmount / peopleCount;
    System.out.println("1인당 결제 금액 : " + amountPerPerson);
  }
}

// RuntimeException : 프로그램 실행 중에 발생한 에러
class 더치페이_인원수가_0명_이하인_Exception extends RuntimeException {
}