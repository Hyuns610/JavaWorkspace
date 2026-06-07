package chap_10;

import java.sql.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class _04_ListAndStream {
  public static void main(String[] args) {
    int[] arr = {3, 17, 43, 2, 12, 14, 30, 5, 11, 36};
    System.out.println(Arrays.toString(arr));

    List<Integer> list = new ArrayList<>();

    // filter 시작
    for(int n : arr) if(n % 2 == 0) list.add(n);
    // filter 끝

    // map 시작
    for(int i = 0; i < list.size(); i++) {
      int newValue = list.get(i) * 2;
      list.set(i, newValue);
    }
    // map 끝

    System.out.println(list);

    arr = new int[] {3, 17, 43, 2, 12, 14, 30, 5, 11, 36};
    list = Arrays.stream(arr)
        .filter(i -> i % 2 == 0)
        .map(i -> i * 2)
        .boxed()
        // .toList(); // toList : 리스트 객체로 변환시키되 불가변한 객체로 변환시킨다.
        .collect(Collectors.toList());

    System.out.println(list);
  }
}
