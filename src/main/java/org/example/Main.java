package org.example;


import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("명언 앱 실행");
        List<Article> aritlc = new ArrayList<>();
        int id = 0;
        while (true) {
            System.out.print("명령어 ) ");
            String cmd = input.nextLine();
            if (cmd.equals("등록")) {
                int lastId = id + 1;
                System.out.print("명언: ");
                String body = input.nextLine();
                System.out.print("작가: ");
                String witer = input.nextLine();
                System.out.println(lastId + "번 명언이 등록되었습니다.");
                Article article = new Article(lastId, body, witer, LocalDateTime.now());
                aritlc.add(article);
                id++;
            } else if (cmd.equals("목록")) {
                System.out.println("번호   /    작가     /    명언");
                for (int i = aritlc.size() - 1; i >= 0; i--) {
                    Article article = aritlc.get(i);
                    System.out.printf("%d      %s     %s     \n", article.getLastId(), article.getWiter(), article.getBody());
                }
            } else if (cmd.contains("수정")) {
                String modify = cmd.substring(cmd.length() - 1, cmd.length());
                for (Article article : aritlc) {
                    if (article.getLastId() == Integer.parseInt(modify)) {
                        System.out.printf("작가:%s        명언:%s\n", article.getWiter(), article.getBody());
                        System.out.print("명언: ");
                        String body = input.nextLine();
                        article.setBody(body);
                        System.out.print("작가: ");
                        String witer = input.nextLine();
                        article.setWiter(witer);
                        System.out.println(modify + "번 명언이 수정되었습니다.");
                        break;
                    }
                }

            } else if (cmd.contains("상세보기")) {
                String ditail = cmd.substring(cmd.length() - 1, cmd.length());
                for (Article article : aritlc) {
                    if (article.getLastId() == Integer.parseInt(ditail)) {
                        System.out.printf("%s        %s     %s\n", article.getWiter(), article.getBody(), article.getNow());
                        break;
                    }
                    if (article.equals(ditail) == false) {
                        System.out.println(ditail + "번 글이 존재하지 않습니다.");
                    }
                }
            } else if (cmd.contains("삭제")) {
                String delete = cmd.substring(cmd.length() - 1, cmd.length());
                for (Article article : aritlc) {
                    if (article.getLastId() == Integer.parseInt(delete)) {
                        aritlc.remove(article);
                        System.out.println(delete + "번 명언이 삭제되었습니다.");
                        break;
                    }
                }

            }
        }
    }
}

