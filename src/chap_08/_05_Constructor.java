package chap_08;

public class _05_Constructor {
  public static void main(String[] args) {
    System.out.println("== 홍길동 자기소개 ==");
    사람 a홍길동 = new 홍길동();
    System.out.printf("이름 : %s\n", a홍길동.이름);
    System.out.printf("나이 : %d\n", a홍길동.나이);

    System.out.println("== 홍길순 자기소개 ==");
    사람 a홍길순 = new 홍길순();
    System.out.printf("이름 : %s\n", a홍길순.이름);
    System.out.printf("나이 : %d\n", a홍길순.나이);
  }
}

class 사람 {
  String 이름;
  int 나이;

  //생성자 메서드 : 객체 생성 시 딱 한번 실행
  사람() {
    this.나이 = 20;
  }

  // 메서드 오버로딩
  사람(int 나이) {
    this.나이 = 나이;
  }

  사람(String 이름, int 나이) {
    this.이름 = 이름;
    this.나이 = 나이;
  }
}

// 상속은 부모 클래스가 가지고 있는 속성과 기능을 물려받는다.
// 부모 클래스에 생성자 메서드가 있으면 해당 메서드도 같이 물려받는다.
// 홍길동 객체가 생성되면 '사람()' 생성자 메서드가 먼저 실행되고, '홍길동' 생성자 메서드가 실행된다.
class 홍길동 extends 사람{
  홍길동() {
    this.이름 = "홍길동";
  }
}

class 홍길순 extends 사람{
  홍길순() {
    this.이름 = "홍길순";
  }
}
