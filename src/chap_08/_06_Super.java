package chap_08;

public class _06_Super {
  public static void main(String[] args) {
    강아지 a강아지 = new 강아지();
    a강아지.숨쉬다();
  }
}

class 동물1 {
  // 1번
  동물1() {
    System.out.println("동물() 실행됨");
  }

  // 2번
  동물1(String 이름) {
    System.out.println("동물(String 이름) 실행됨");
  }

  void 숨쉬다() {
    System.out.println("동물이 숨을 쉽니다.");
  }
}

class 강아지 extends 동물1 {
  // 1번
  강아지() {
    // System.out.println("강아지() 실행됨");
    super("복실이"); // 부모 클래스의 '생성자 메서드' 호출
  }
  void 숨쉬다() {
    // System.out.println("강아지가 숨을 쉽니다.");
    super.숨쉬다(); // 부모 클래스의 '메서드' 호출
  }
}