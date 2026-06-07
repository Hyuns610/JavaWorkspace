package chap_09;

import java.sql.Array;
import java.util.ArrayList;
import java.util.List;

public class _06_ArrayList2 {
  public static void main(String[] args) {
    // 리스트 선언
    // List<String> list = new ArrayList<>();

    // 리스트 초기화
    List<String> list = new ArrayList<>(List.of("배", "망고", "포도"));

    System.out.println("== 리스트 데이터 추가 : add() ==");
    list.add("사과");
    list.add("딸기");
    list.add("바나나");

    System.out.println(list);

    System.out.println("== 리스트 데이터 조회 : get() ==");
    System.out.println(list.get(0));
    System.out.println(list.get(1));
    System.out.println(list.get(2));

    // 자바 21에서 나온 신문법 : getFirst(), getLast()
    // System.out.println("list.getFirst() : " + list.getFirst());
    // System.out.println("list.getLast() : " + list.getLast());

    // 마지막 요소값에 접근
    System.out.println("마지막 요소값 : " + list.get(list.size() - 1));

    System.out.println("== 리스트 사이즈 : size() ==");
    System.out.println("list.size() : " + list.size());

    System.out.println("== 리스트 데이터 수정 : set() ==");
    System.out.println("수정 전 : " + list);
    list.set(0, "수박");
    list.set(1, "람부탄");

    System.out.println("수정 후 : " + list);

    System.out.println("== 리스트 데이터 제거 : remove() ==");
    System.out.println("제거 전 : " + list);
    list.remove(0);

    System.out.println("제거 후 : " + list);

    System.out.println("== 리스트 데이터 존재여부 확인 : contains() ==");
    System.out.println("수박 포함 여부 : " + list.contains("수박"));
    System.out.println("람부탄 포함 여부 : " + list.contains("람부탄"));

    System.out.println("== 리스트 데이터 위치 확인 : indexOf() ==");
    // 찾고자 하는 데이터가 존재하지 않으면 -1 반환
    System.out.println("수박 위치 : " + list.indexOf("수박"));
    System.out.println("람부탄 위치 : " + list.indexOf("람부탄"));

    System.out.println("== 리스트 초기화 ==");
    // List.of() : 불변 리스트를 생성하는 메서드
    // 리스트 요소값을 조회는 가능하지만 추가, 수정, 삭제는 불가능하다.

    List<Integer> numbers = List.of(1, 2, 3, 4, 5);
    System.out.println(numbers);

    List<Integer> numbers2 = new ArrayList<>(List.of(1, 2, 3, 4, 5));
    System.out.println(numbers2);
    numbers2.add(10);
    System.out.println(numbers2);

    System.out.println("== 리스트 부분 출력 : subList(start, end) ==");
    List<Integer> nums = new ArrayList<>(List.of(10, 20, 30, 40, 50));
    // start부터 end 이전의 요소값 까지만 출력
    System.out.println(nums.subList(0, 3));

    System.out.println("== 리스트 정렬 : sort() ==");
    List<Integer> unSortedNums = new ArrayList<>(List.of(30, 50, 10, 40, 20));
    unSortedNums.sort(null); // null을 넣으면 기본 오름차순 정렬
    System.out.println(unSortedNums);

    unSortedNums.sort((o1, o2) -> o2 - o1);
    System.out.println(unSortedNums);

    // 역순 내림차순 청렬
    unSortedNums.sort((o1, o2) -> {
      System.out.println(o1 + ", " + o2);
      System.out.println("o2 - o1 : " + (o2 - o1));
      return o2 - o1; // 내림차순 정렬
    });
    System.out.println(unSortedNums);

    System.out.println("== 반복문을 이용한 리스트 순회 ==");
    List<Integer> listNumbers = new ArrayList<>();

    for (int i = 1; i <= 10; i++) listNumbers.add(i);
    System.out.println(listNumbers);

    System.out.println("== 리스트 순회 v1 ==");
    for (int i = 0; i < listNumbers.size(); i++) {
      System.out.print(listNumbers.get(i) + " ");
    }

    System.out.println();

    System.out.println("== 리스트 순회 v2 ==");
    for (int num : listNumbers) System.out.print(num + " ");

    System.out.println();

    System.out.println("== 리스트 순회 v3 ==");
    // forEach
    // () -> {} : 람다식
    listNumbers.forEach(System.out::println); // 메서드 참조문법 (soutc)

    System.out.println();

    System.out.println("== 리스트 역순 출력 ==");
    for (int i = listNumbers.size() - 1; i >= 0; i--) {
      System.out.println(listNumbers.get(i));
    }
  }
}
