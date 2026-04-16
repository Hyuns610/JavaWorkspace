package chap_07;

// 각각의 자동차가 서로 다른 최고속력으로 달리게 해주세요

public class _Quiz_Class {
  public static void main(String[] args) {
    자동차 a자동차1 = new 자동차();
    자동차 a자동차2 = new 자동차();
    자동차 a자동차3 = new 자동차();
    a자동차1.최고속력 = 200;
    a자동차2.최고속력 = 100;
    a자동차3.최고속력 = 300;
    a자동차1.달리다();
    a자동차2.달리다();
    a자동차3.달리다();
  }
}
class 자동차 {
  int 최고속력;

  void 달리다() {
    System.out.printf("자동차가 %dkm로 달립니다.\n", this.최고속력);
  }
}
