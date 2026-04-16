package chap_07;
import java.util.Arrays;
import java.util.Scanner;

public class _01_Scanner {
  public static void main(String[] args) {
    // 입력문 : Scanner

    Scanner sc = new Scanner(System.in); // 객체
    /*int num1 = sc.nextInt();
    int num2 = sc.nextInt();
    System.out.println("num1 : " + num1);
    System.out.println("num2 : " + num2);*/

    // split(" ") : 공백을 기준으로 문자열을 나눔
    String str = sc.nextLine().trim();
    String[] strBits = str.split(" ");
    System.out.println(Arrays.toString(strBits));

    System.out.println(strBits[0] + strBits[1]);

    int a = Integer.parseInt(strBits[0]);
    int b = Integer.parseInt(strBits[1]);
    System.out.println(a + b);

    sc.close(); // Scanner 닫기 (메모리 반납)
  }
}
