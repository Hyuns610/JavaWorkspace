package chap_09;

public class _02_GenericClass {
  public static void main(String[] args) {
    저장소<Integer> a저장소1 = new 저장소();

    a저장소1.setData(30);
    int a = a저장소1.getData();

    System.out.println(a);

    저장소<Double> a저장소2 = new 저장소();

    a저장소2.setData(5.5);
    double b = a저장소2.getData();

    System.out.println(b);

    저장소<사과> a저장소3 = new 저장소();

    a저장소3.setData(new 사과());
    사과 c = a저장소3.getData();

    System.out.println(c);
  }
}

// 제너릭 클래스
// <T> : 타입
class 저장소<T> {
  private Object data;

  public T getData() {
    return (T) data;
  }

  public void setData(T data) {
    this.data = (T) data;
  }
}

class 사과 {

}
