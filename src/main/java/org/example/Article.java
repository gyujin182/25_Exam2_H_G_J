package org.example;

import java.time.LocalDateTime;

class Article {
    int lastId;
    String witer;
    String body;
    LocalDateTime now;


    public String toString() {
        return "Article{" +
                "body='" + body + '\'' +
                ", lastId=" + lastId +
                ", witer='" + witer + '\'' +
                '}';
    }

    public String getBody() {
        return body;
    }


    public void setBody(String body) {
        this.body = body;
    }

    public int getLastId() {
        return lastId;
    }

    public void setLastId(int lastId) {
        this.lastId = lastId;
    }

    public String getWiter() {
        return witer;
    }

    public void setWiter(String witer) {
        this.witer = witer;
    }

    public LocalDateTime getNow() {
        return now;
    }

    public void setNow(LocalDateTime now) {
        this.now = now;
    }

    public Article(int lastId, String witer, String body, LocalDateTime now) {
        this.lastId = lastId;
        this.witer = witer;
        this.body = body;
        this.now = LocalDateTime.now();
    }

}
