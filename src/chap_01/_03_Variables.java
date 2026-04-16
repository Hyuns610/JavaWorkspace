package chap_01;

public class _03_Variables {
  public static void main(String[] args) {
    String name = "정현식";
    int hour = 15;

    System.out.println(name + "님, 배송이 시작됩니다. " + hour + "시에 방문 예정입니다.");
    System.out.println(name + "님, 배송이 완료되었습니다.");

    double score = 90.5;
    char grade = 'A';
    name = "강백호";
    System.out.println(name + "님의 평균 점수는 " + score + "점입니다.");
    System.out.println("학점은 " + grade + "입니다.");

    boolean pass = true;
    System.out.println("이번 시험에 합격했을까요? " + pass);

    double d = 3.141592653589793238;
    float f = 3.141592653589793238F;
    System.out.println(d);
    System.out.println(f);

    long l = 1000000000000L;
    l = 1_000_000_000_000L;
    System.out.println(l);

    System.out.printf("원주율 : %.2f\n", d);

    String rs = String.format("%s", name);
    System.out.println(rs);

    String rs2 = "안녕하세요. 저는 %s입니다.".formatted(name);
    System.out.println(rs2);
  }
}
