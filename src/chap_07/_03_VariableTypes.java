package chap_07;

public class _03_VariableTypes {
  public static void main(String[] args) {
    // 전역변수, 지역변수, 매개변수

    Test t1 = new Test();
    t1.func1(100);
    t1.func2();

    if(true) {
      int 테스트 = 100; // 조건문 안에서 생성된 지역변수
    }
    // System.out.println(테스트);
  }
}

class Test {
  // 인스턴스변수, 멤버 변수, 필드 변수, 전역 변수
  // 전역 변수 : 전역 공간에 선언된 변수
  // 전역 변수는 함수 내부로 접근하는 것이 가능하다
  // 전역 변수는 함수 내부에서 값을 수정하는 것이 가능하다
  int a = 1000;

  // 지역변수는 함수가 실행되면 생성되고, 함수가 종료되면 소멸된다
  // 전역변수, 지역변수 명이 동일한 경우에는 함수는 지역변수를 우선순위로 삼는다
  // 지역변수는 함수 외부로 접근이 불가능하다
  void func1(int a) { // 매개변수(지역변수) : 함수 외부에서 넘겨준 인자값에 의해 값이 정해진다
    System.out.println("== func1 실행 ==");
    int val = 50; // 일반지역변수 : 함수 내부에서 값이 정해진다
    System.out.printf("a : %d\n", a);
  }

  void func2() {
    System.out.println("== func2 실행 ==");
    System.out.printf("변경 전 a : %d\n", a);
    a++;
    System.out.printf("번경 후 a : %d\n", a); // 전역변수 값
  }
}
