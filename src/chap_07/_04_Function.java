package chap_07;

public class _04_Function {
  public static void main(String[] args) {
    // 함수 정의 및 실행, 매개변수, 리턴
    // 어떤 연산 이후에는 결과값만 남는다.
    int rs = Calculator.plus(10, 20);
    System.out.printf("rs : %d\n", rs);

    System.out.printf("minus rs : %d\n", Calculator.minus(50, 10));

    double rs2 = Calculator.divide(10, 3.0);
    System.out.printf("rs2 : %f\n", rs2);

    int age = 20;
    System.out.printf("%d살은 성인 나이입니까? : %b\n", age, 나이판별기.isAdultAge(age));

    age = 10;
    System.out.printf("%d살은 성인 나이입니까? : %b\n", age, 나이판별기.isAdultAge(age));
  }
}

class Calculator {
  // static : 정적
  // static 키워드를 붙이면 별도의 객체화 없이도 변수 및 함수에 접근이 가능
  // 클래스 안에 있는 기능을 쓰려면 new 클래스()로 객체화를 해야하지만 static이 붙으면 설계도에서 바로 기능을 꺼내쓸 수 있다.

  // 함수에 데이터 타입이 존재하는 경우 리턴은 선택이 아니라 필수다.
  static int plus(int a, int b) {
    return a + b; // 리턴 : 함수 실행 결과값
  }

  // 정적 메서드 : 별도의 객체화 없이도 해당 함수를 호출 가능
  static int minus(int a, int b) {
    return a - b;
  }

  static double divide(int a, double b) {
    return a / b;
  }
}

class 나이판별기 {
  static boolean isAdultAge(int age) {
    /*
    // v1
    if(age >= 20) {
      return true;
    }
    else {
      return false;
    }*/

    // v2
    /* if (age >= 20) {
      return true; // 함수는 리턴을 만나면 함수가 그 즉시 종료된다.
    }
    return false;*/

    // v3
    return age >= 20;
  }
}