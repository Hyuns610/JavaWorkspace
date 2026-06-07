package chap_10;

import java.util.Arrays;

public class _03_StreamAndArray2 {
  public static void main(String[] args) {
    // 일반 작업
    int[] arr = {3, 17, 43, 2, 12, 14, 30, 5, 11, 36};
    System.out.println(Arrays.toString(arr));

    // 짝수 개수 파악
    int resultArrLen = 0;
    for(int n : arr) if (n % 2 == 0) resultArrLen++;

    // filter 시작
    int[] resultArr = new int[resultArrLen];
    int resultArrIdx = -1;
    for(int n : arr) {
      if(n % 2 == 0) resultArr[++resultArrIdx] = n;
    }
    // filter 끝

    System.out.println(Arrays.toString(resultArr));

    // map 시작
    for(int i = 0; i < resultArr.length; i ++) {
      resultArr[i] *= 2;
    }
    // map 끝

    System.out.println(Arrays.toString(resultArr));

    arr = new int[] {3, 17, 43, 2, 12, 14, 30, 5, 11, 36};

    resultArr = Arrays.stream(arr)
        .filter(i -> i % 2 == 0)
        .map(i -> i * 2)
        .toArray();
    System.out.println(Arrays.toString(resultArr));
  }
}
