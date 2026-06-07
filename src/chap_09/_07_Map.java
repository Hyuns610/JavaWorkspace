package chap_09;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class _07_Map {
  public static void main(String[] args) {
    // 맵 생성
    // LinkedHashMap : 순서 유지
    // 둘 다 HashMap 이면 Hash 생략 가능, 타입이 같으면 생략 가능
    // Map<String, Integer> agesMap = new HashMap<>();
    Map<String, Integer> agesMap = new LinkedHashMap<>();

    // 맵 : key, value 가 한 쌍을 이루는 자료구조
    agesMap.put("철수", 10); // key, value
    agesMap.put("민수", 20);
    agesMap.put("영희", 30);

    System.out.println(agesMap); // {}

    System.out.println(agesMap.get("철수"));
    System.out.println(agesMap.get("민수"));
    System.out.println(agesMap.get("영희"));

    agesMap.put("영수", 40);
    System.out.println(agesMap.get("영수"));

    agesMap.remove("민수"); // 민수 나이 제거
    System.out.println(agesMap.get("영수"));
  }
}
