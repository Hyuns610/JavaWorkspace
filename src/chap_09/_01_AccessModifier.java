package chap_09;

import java.sql.SQLOutput;

public class _01_AccessModifier {
  public static void main(String[] args) {
    // 접근 제한자

    Person person = new Person();
    person.setName("홍길동");
    person.setAge(20);

    System.out.println("이름 : " + person.getName());
    System.out.println("나이 : " + person.getAge());

  }
}

// 같은 패키지내에 클래스가 있는 경우 public 을 붙이지 않고도 메서드에 접근이 가능
// 클래스가 서로 다른 패키지에 존재하는 경우 public 을 붙이지 않으면 메서드에 접근이 불가능
// 클래스 내부에 필드 변수는 private 로 잠가놔야 한다.

// 접근 제한자 사용 이유
// 캡슐화 : 객체 내부에 있는 데이터를 보호한다, 외부로부터 데이터를 숨긴다.
// 정보 은닉 : 내부 데이터를 외부에서 직접 접근 못하도록 제한, 데이터의 무결성을 보호하고 유지보수성을 향상

class Person {
  // private, public
  // private : 클래스 내부에서만 접근이 가능, 외부에서 직접 데이터 수정이 불가능
  private String name;
  private int age;

  // getter, setter
  // getter : private 필드의 값을 반환하는 메서드
  public String getName() {
    return name;
  }

  // setter : private 필드의 값을 설정하는 메서드, 유효성 검사 등을 추가 가능
  public void setName(String name ){
    this.name = name;
  }

  public int getAge() {
    return age;
  }

  public void setAge(int age) {
    if(age > 0) { // 유효성 검사
      this.age = age;
    } else {
      System.out.println("나이는 0보다 커야합니다.");
    }
  }
}