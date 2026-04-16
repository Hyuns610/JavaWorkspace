package chap_08;

public class _03_VariableArguments {
  public static void main(String[] args) {
    int rs = Calculator.plus(10, 20);
    System.out.printf("rs : %d\n", rs);

    rs = Calculator.plus(10, 20, 30);
    System.out.printf("rs : %d\n", rs);

    rs = Calculator.plus(10, 20, 30, 40);
    System.out.printf("rs : %d\n", rs);

    rs = Calculator.plus(10, 20, 30, 40, 50);
    System.out.printf("rs : %d\n", rs);

    // Calculator.plus2(10, 20, 5.5, 6.4);
    // Calculator.plus2(10, 20, 6.4);
    // Calculator.plus2(6.4, 10, 20, 30); 가능
    // Calculator.plus2(10, 20, 30, 40, 50);
  }
}

class Calculator {
  static int plus(int a, int b) {
    return a + b;
  }

  static int plus(int a, int b, int c) {
    return a + b + c;
  }

  static int plus(int a, int b, int c, int d) {
    return a + b + c + d;
  }

  // 가변인자
  // 가변인자는 배열로 취급된다.
  static int plus(int... args) {
    int sum = 0;
    for (int num : args) {
      sum += num;
    }
    return sum;
  }

  // 함수에서 매개변수로 가변인자는 딱 하나만 사용 가능
  // static void plus2(int... args, double... args2) {}
  // 가변인자는 무조건 맨 뒤에 작성해줘야 한다.
  // static void plus2(int... args, double args2) {}
  // 맨 뒤에 적으면 가능
  /*static void plus2(double args1, int... args2) {
    double sum = args1;
    for (int num : args2) {
      sum += num;
    }
    System.out.printf("rs : %f\n", sum);
  }*/

  // arr : 배열변수는 주소값을 전달해줘야 한다.
  // static void plus2(int[] arr) {}
}
