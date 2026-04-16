package chap_07;

public class _06_Inheritance {
  public static void main(String[] args) {
    // RPG 게임
    전사 a전사 = new 전사();
    a전사.attackPoint = 90;
    a전사.defensePoint = 110;

    a전사.걷기();
    a전사.빠르게_뛰다();
    a전사.칼을_휘두르다();

    마법사 a마법사 = new 마법사();
    a마법사.attackPoint = 120;
    a마법사.defensePoint = 50;

    a마법사.걷기();
    a마법사.빠르게_뛰다();
    a마법사.파이어볼_발사();

    도적 a도적 = new 도적();
    a도적.attackPoint = 100;
    a도적.defensePoint = 75;

    a도적.걷기();
    a도적.빠르게_뛰다();
    a도적.은신();
  }
}

// 부모 클래스 : 상속을 해주는 입장
class 캐릭터 {
  int attackPoint;
  int defensePoint;

  void 걷기() {
    System.out.println("걷습니다.");
  }

  void 빠르게_뛰다() {
    System.out.println("빠르게 뜁니다.");
  }

  void 하늘을_날다() {
    System.out.println("하늘을 납니다.");
  }
}

// 전사 is a 캐릭터 (전사는 캐릭터이다)
// 자식 클래스 : 상속을 받는 입장
class 전사 extends 캐릭터 {
  void 칼을_휘두르다() {
    System.out.println("칼을 힘차게 휘두릅니다.");
  }
}

class 마법사 extends 캐릭터 {
  void 파이어볼_발사() {
    System.out.println("파이어볼을 발사합니다.");
  }
}

class 도적 extends 캐릭터 {
  void 은신() {
    System.out.println("몸을 숨깁니다.");
  }
}