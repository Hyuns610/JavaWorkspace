package chap_08;

public class _04_AbstractClass {
  public static void main(String[] args) {
    장비 a장비1 = new 검();
    장비 a장비2 = new 궁();
    장비 a장비3 = new 총();

    장비[] 장비들 = new 장비[3];
    장비들[0] = a장비1;
    장비들[1] = a장비2;
    장비들[2] = a장비3;

    for(장비 a장비 : 장비들) a장비.작동();
  }
}

// 추상 클래스 - 객체 생성 불가능
// 추상 클래스를 상속받는 자식클래스는 메서드 오버라이드가 필수이다.
// 순도 100% 추상 클래스, 추상메서드

/*
abstract class 장비 {
  // 추상 메서드
  abstract void 작동();
}
*/

// 순도 100% 추상 클래스는 인터페이스로 변경이 가능하다.
interface 장비 {
  void 작동();
}

interface 부엌도구 {
  void 작동();
}

// 인터페이스는 다중상속이 가능하다.
// 메서드 오버라이드로 인해 자식은 어차피 자신의 메서드를 작동하기 때문
// 인터페이스 상속 implements
class 검 implements 장비, 부엌도구 {
  public void 작동() {
    System.out.println("검 작동");
  }
}

class 궁 implements 장비 {
  public void 작동() {
    System.out.println("궁 작동");
  }
}

class 총 implements 장비 {
  public void 작동() {
    System.out.println("총 작동");
  }
}