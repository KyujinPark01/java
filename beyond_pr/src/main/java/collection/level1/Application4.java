package collection.level1;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;

public class Application4 {
    public static void main(String[] args) {
//        학생 ID 입력('exit' 입력 시 종료): hello
//        ID가 추가 되었습니다.
//                학생 ID 입력('exit' 입력 시 종료): java
//        ID가 추가 되었습니다.
//                학생 ID 입력('exit' 입력 시 종료): programmer
//        ID가 추가 되었습니다.
//                학생 ID 입력('exit' 입력 시 종료): java
//        이미 등록 된 ID입니다.
//        학생 ID 입력('exit' 입력 시 종료): exit
//        모든 학생의 ID : [java, programmer, hello]

        Set<String> set = new HashSet<>();
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.print("학생 ID 입력('exit' 입력 시 종료): ");
            String next = sc.next();
            if (next.equals("exit")) {
                break;
            }
            if (set.contains(next)) {
                System.out.println("이미 등록 된 ID입니다.");
            } else {
                set.add(next);
                System.out.println("ID가 추가 되었습니다.");
            }
        }

        System.out.println("모든 학생의 ID : " + set);
    }
}
