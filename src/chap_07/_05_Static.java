package chap_07;

// 접근 규칙
// static 메서드 : static 변수만 직접 접근 가능
// 일반 메서드 : static 및 일반 변수 모두 접근 가능

// 생명주기 및 특징
// static : 프로그램 시작 시 로드 ~ 종료 시 소멸
// 일반(Instance) : 객체 생성 시 생성 ~ GC에 의해 소멸

// 메서드 영역 (Static Area / MetaSpace)
// 객체와 객체의 일반변수는 Heap 에 생성되지만 Static 변수는 Static Area 에 생성(공공)
// static 변수는 객체화 하지 않고 변수에 접근 가능

public class _05_Static {
  public static void main(String[] args) {
    Person p1 = new Person();
    p1.age = 20;
    p1.name = "김철수";
    p1.introduce(); // 이 당시에는 hobby 라는 변수는 static 영역에 있지만 값이 초기화 되지 않았기 때문에 null 이 나온다.

    Person.hobby = "테니스";

    p1.introduce();

    p1.hobby = "축구";

    System.out.println(Person.hobby); // 축구

    Person.run();
  }
}

class Person {
  int age;
  String name;
  // static 변수 : 별도의 객체화 하지 않고 변수에 접근 가능
  static String hobby;

  void introduce() {
    System.out.println("자기소개 한다.");
    System.out.println("이름 : " + name);
    System.out.printf("취미 : %s\n", hobby);
  }

  static void run() {
    // 일반 변수는 static 메서드의 접근이 불가능하다.
    // static 메서드는 실행할 때 생성이 되는데 일반 변수는 객체가 생성이 되어야 생성되기 때문
    // System.out.printf("%s가 달립니다.\n", name);
    System.out.println("달립니다.");
  }
}
