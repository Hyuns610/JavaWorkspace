package chap_08;

public class _Quiz_Polymorphism {
  public static void main(String[] args) {
    무기 a무기 = new 칼1();
    a무기.공격();
    // 출력 : 칼로 공격합니다.
  }
}

class 무기 {
  void 공격() {
  }
}

class 칼1 extends 무기 {
  void 공격() {
    System.out.println("칼로 공격합니다.");
  }
}
