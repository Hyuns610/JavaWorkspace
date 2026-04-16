package chap_08;

public class _Quiz_Constructor {
  public static void main(String[] args) {
    new 인간().걷다();

    System.out.println(new 인간().a왼팔.길이 + "cm");
    // 출력 : 100cm
  }
}

// 인간 객체 생성 -> a왼팔 변수 생성 : 초기값 null -> 인간 생성자 메서드 실행 -> a왼발 변수에 팔 객체 연결
// 팔 객체 생성 -> 길이 변수 생성 : 초기값 0 -> 팔 생성자 메서드 실행 -> 길이 변수에 100 할당
class 인간 {
  팔 a왼팔;

  인간() {
    this.a왼팔 = new 팔();
  }

  void 걷다() {
    System.out.println("인간 걷는다.");
  }
}

class 팔 {
  int 길이;
  팔() {
    this.길이 = 100;
  }
}
