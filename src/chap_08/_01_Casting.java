package chap_08;

public class _01_Casting {
  public static void main(String[] args) {
    // 형변환 : 수동형변환, 자동형변환
    // 기존에 데이터타입에서 다른 데이터 타입으로 형이 변환되는 것을 의미

    // 자바는 안전하다고 생각하는 경우에는 자동형변환을 허용해준다.
    // 안전한 상황 : 값의 손실이 발생하지 않는 경우
    /*int a = 10;
    double b = a; // 자동형변환
    System.out.println("a : " + a);
    System.out.println("b : " + b);*/

    // 안전하지 않은 상황 : 값의 손실이 발생할 수 있는 경우
    double a = 10.5;
    int b = (int) a; // 수동형변환
    System.out.println("a : " + a);
    System.out.println("b : " + b);
  }
}
