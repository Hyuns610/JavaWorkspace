package chap_09;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class _05_ArrayList {
  public static void main(String[] args) {
    // exam1();
    // exam2();
    // exam3();
    exam4();

  }
  static void exam1() {
    System.out.println("== 예제 1번 ==");
    int articlesSize = 0;
    Article[] articles = new Article[1000];
    articles[0] = new Article();
    articlesSize++;
    articles[1] = new Article();
    articlesSize++;
    articles[2] = new Article();
    articlesSize++;
    articles[3] = new Article();
    articlesSize++;
    articles[4] = new Article();
    articlesSize++;

    for (int i = 0; i < articlesSize; i++) {
      System.out.println(articles[i].id);
      System.out.println(articles[i].createDate);
      System.out.println(articles[i].title);
    }
  }

  static void exam2() {
    System.out.println("== 예제 2번 ==");
    ArrayList articles = new ArrayList(); // Object 타입
    articles.add(new Article()); // 0
    articles.add(new Article()); // 1
    articles.add(new Article()); // 2
    articles.add(new Article());
    articles.add(new Article());

    for (int i = 0; i < articles.size(); i++) {
      Article article = (Article) articles.get(i);
      System.out.println(article.id);
      System.out.println(article.createDate);
      System.out.println(article.title);
    }
  }

  static void exam3() {
    System.out.println("== 예제 3번 ==");
    ArrayList<Article> articles = new ArrayList<Article>();
    articles.add(new Article()); // 0
    articles.add(new Article()); // 1
    articles.add(new Article()); // 2
    articles.add(new Article());
    articles.add(new Article());

    for (int i = 0; i < articles.size(); i++) {
      Article article = articles.get(i);
      System.out.println(article.id);
      System.out.println(article.createDate);
      System.out.println(article.title);
    }
  }

  static void exam4() {
    System.out.println("== 예제 4번 ==");
    List<Article> articles = new ArrayList<>(); // 둘 다 ArrayList면 Array 생략 가능, 둘 다 Article이면 Article 생략 가능
    articles.add(new Article()); // 0
    articles.add(new Article()); // 1
    articles.add(new Article()); // 2
    articles.add(new Article());
    articles.add(new Article());

    for (int i = 0; i < articles.size(); i++) {
      Article article = articles.get(i);
      System.out.println(article.id);
      System.out.println(article.createDate);
      System.out.println(article.title);
    }
  }

}

class Article {
  static int lastId;
  int id;
  LocalDateTime createDate;
  String title;

  // static : 전용 생성자
  // 프로그램 실행 시 딱 한번 실행
  static {
    lastId = 0;
  }

  // LocalDateTime.now() : 현재 시분초를 알아서 구해줌
  Article() {
    this(++lastId, LocalDateTime.now(), "제목" + lastId);
  }

  Article(int id, LocalDateTime createDate, String title) {
    this.id = id;
    this.createDate = createDate;
    this.title = title;
  }
}