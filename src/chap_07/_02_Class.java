package chap_07;

import java.util.Arrays;

public class _02_Class {
  public static void main(String[] args) {
    // 배열의 한계와 한계를 극복하기 위한 class 개념
    // 배열의 한계 : 여러 타입의 데이터를 한번에 다루기가 불가능
    // 사람의 나이, 이름, 사는 곳, 취미, 좋아 하는 음식, 결혼 여부 등등

    // 객체는 객체를 생성하기 위한 설계도가 필요하다
    // 설계도를 의미하는 것이 class (객체 x)
    // new : 객체를 생성하는 행위
    사람 a사람1 = new 사람(); // 참조변수
    a사람1.나이 = 20;
    a사람1.이름 = "김철수";
    a사람1.사는곳 = "안산";
    a사람1.결혼여부 = false;

    System.out.println(a사람1);
    System.out.println(a사람1.나이);
    System.out.println(a사람1.이름);
    System.out.println(a사람1.사는곳);
    System.out.println(a사람1.결혼여부);

    // 함수 실행
    a사람1.자기소개();

    a사람1.나이 = 21;
    a사람1.사는곳 = "시흥";
    a사람1.결혼여부 = true;
    a사람1.자기소개();

    사람 a사람2 = new 사람();
    a사람2.나이 = 25;
    a사람2.이름 = "김영희";
    a사람2.사는곳 = "부산";
    a사람2.결혼여부 = false;
    a사람2.자기소개();
  }
}

// 사용자 정의 객체
// 클래스 시작은 대문자
// 클래스 내부에는 속성과 기능을 정의할 수 있다
// 속성은 변수로 만들고 기능은 함수로 만든다
// 명사적인 표현은 변수로 만들고, 동사적인 표현은 함수로 만든다
class 사람 {
  int 나이;
  String 이름;
  String 사는곳;
  Boolean 결혼여부;

  // void 함수명() {}
  // 함수 정의
  void 자기소개() {
    // this : 객체 자기 자신
    int 나이 = this.나이; // 내 객체의 나이를 직접 출력

    // this는 생략이 가능하다
    System.out.println("== 자기소개 시작 ==");
    System.out.printf("나이 : %d살\n", 나이);
    System.out.printf("이름 : %s\n", this.이름);
    System.out.printf("사는 곳 : %s\n", 사는곳);
    System.out.printf("결혼 여부 : %b\n", 결혼여부);
    System.out.println("== 자기소개 끝 ==");
  }
}

