package chap_08;

public class _Quiz_Constructor2 {
  public static void main(String[] args) {
    int 엄지손가락_길이 = new 사람인().a오른팔.a손.a엄지손가락.길이;
    System.out.println(엄지손가락_길이 + "cm");
    // 출력 : 5cm
  }
}

class 사람인 {
  팔2 a오른팔;
  사람인() {
    a오른팔 = new 팔2();
    a오른팔.a손 = new 손();
    a오른팔.a손.a엄지손가락 = new 손가락();
    a오른팔.a손.a엄지손가락.길이 = 5;
  }
}

class 팔2 {
  손 a손;
}

class 손 {
  손가락 a엄지손가락;
}

class 손가락 {
  int 길이;
}