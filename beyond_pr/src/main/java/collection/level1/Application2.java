package collection.level1;

import java.util.*;

public class Application2 {
    public static void main(String[] args) {
//    방문 URL을 입력하세요 (단, exit를 입력하면 종료) : https://www.google.com/
//    최근 방문 url : [https://www.google.com/]
//    방문 URL을 입력하세요 (단, exit를 입력하면 종료) : https://github.com/
//    최근 방문 url : [https://github.com/, https://www.google.com/]
//    방문 URL을 입력하세요 (단, exit를 입력하면 종료) : https://www.notion.so/
//    최근 방문 url : [https://www.notion.so/, https://github.com/, https://www.google.com/]
//    방문 URL을 입력하세요 (단, exit를 입력하면 종료) : https://www.naver.com/
//    최근 방문 url : [https://www.naver.com/, https://www.notion.so/, https://github.com/, https://www.google.com/]
//    방문 URL을 입력하세요 (단, exit를 입력하면 종료) : https://github.com/
//    최근 방문 url : [https://github.com/, https://www.naver.com/, https://www.notion.so/, https://github.com/, https://www.google.com/]
//    방문 URL을 입력하세요 (단, exit를 입력하면 종료) : https://www.google.com/
//    최근 방문 url : [https://www.google.com/, https://github.com/, https://www.naver.com/, https://www.notion.so/, https://github.com/]
//    방문 URL을 입력하세요 (단, exit를 입력하면 종료) : exit

        Deque<String> queue = new ArrayDeque<>();
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.print("방문 URL을 입력하세요 (단, exit를 입력하면 종료) : ");
            String next = sc.next();
            if (next.equals("exit")) {
                break;
            }
            queue.addFirst(next);
            System.out.println(queue);


        }
    }
}
