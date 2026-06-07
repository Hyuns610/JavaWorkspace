package chap_09;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class _08_Map2 {
  public static void main(String[] args) {
    /*Map<String, Article1> articlesMap = new HashMap<>(
        Map.of("조회수가 가장 큰 게시물", new Article1(1, 100), "id가 가장 큰 게시물", new Article1(130, 10))
    );
    System.out.println(articlesMap);*/

    Map<String, Article1> articlesMap = new HashMap<>();

    System.out.println("== Map 사용법 ==");
    System.out.println("== 데이터 추가 : put(key, value) ==");
    articlesMap.put("조회수가 가장 큰 게시물", new Article1(1, 100));
    articlesMap.put("id가 가장 큰 게시물", new Article1(130, 10));

    System.out.println(articlesMap);
    System.out.println("== 데이터 : get(key) ==");
    System.out.println("조회수가 가장 큰 게시물 : " + articlesMap.get("조회수가 가장 큰 게시물"));
    System.out.println("id가 가장 큰 게시물 : " + articlesMap.get("id가 가장 큰 게시물"));

    System.out.println("== 데이터 수정 : put(key) ==");
    articlesMap.put("id가 가장 큰 게시물", new Article1(180, 10));
    System.out.println(articlesMap);

    System.out.println("== 데이터 삭제 : remove(key) ==");
    articlesMap.remove("id가 가장 큰 게시물");
    System.out.println(articlesMap);

    System.out.println("== 데이터 존재 여부 확인 : containsKey(key) ==");
    System.out.println(articlesMap.containsKey("조회수가 가장 큰 게시물"));
    System.out.println(articlesMap.containsKey("id가 가장 큰 게시물"));

    System.out.println("== 반복문을 이용한 데이터 순회 ==");
    Map<String, Integer> agesMap = new LinkedHashMap<>(); // 순서 보장
    agesMap.put("철수", 10);
    agesMap.put("민수", 20);
    agesMap.put("영희", 30);
    agesMap.put("맹구", 40);
    agesMap.put("유리", 50);

    System.out.println("1. keySet() : key를 활용");
    System.out.println(agesMap.keySet()); // key를 리스트로

    for(String key : agesMap.keySet()) {
      System.out.printf("%s : %d살\n", key, agesMap.get(key));
    }

    System.out.println("2. values() : values를 활용");
    System.out.println(agesMap.values()); // value를 리스트로

    for(int value : agesMap.values()) {
      System.out.printf("age : %d살\n", value);
    }

    System.out.println("3. entrySet : key, value를 활용");
    System.out.println(agesMap.entrySet());

    for(Map.Entry<String, Integer> entry : agesMap.entrySet()) {
      System.out.printf("%s : %d살\n", entry.getKey(), entry.getValue());
    }

    agesMap.forEach((key, value) -> System.out.printf("%s : %d살\n", key, value));
  }
}

// 모든 클래스는 Object 클래스를 상속 받는다.
class Article1 {
  int id;
  int hitCount;

  Article1(int id, int hitCount) {
    this.id = id;
    this.hitCount = hitCount;
  }

  @Override // @ : 어노테이션(주석)
  // toString : 객체가 보여질 형태를 변경
  public String toString() {
    return "{id : %d, hitCount : %d}".formatted(id, hitCount);
  }
}