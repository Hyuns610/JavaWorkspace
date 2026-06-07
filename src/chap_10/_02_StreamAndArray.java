package chap_10;

import java.util.Arrays;

public class _02_StreamAndArray {
  public static void main(String[] args) {
    int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
    System.out.println(Arrays.toString(arr));

    /*for(int i = 0; i< arr.length; i++) {
      arr[i] *= 2;
    }*/

    /*int i = -1;
    for(int num : arr) {
      arr[++i] = num * 2;
    }*/

    System.out.println(Arrays.toString(arr));

    // 스트림 방식
    arr = new int[] {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

    // Arrays.stream(arr) : 원본 배열을 기반으로 스트림 객체 생성
    // 스트림은 원본을 기반으로 한 복사본을 생성
    /*int[] result = Arrays.stream(arr)
        .map(n -> {
          return n * 2;
        }).toArray();*/ // 배열 객체로 변환

    int[] result = Arrays.stream(arr)
        .map(n -> n * 2).toArray();

    System.out.println(Arrays.toString(arr)); // 원본은 살아있다.
    System.out.println(Arrays.toString(result));
  }
}
