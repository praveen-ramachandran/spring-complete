package com.play.core.equalshashcode;

import java.util.Objects;

public class ReviewInConsistentHashCode {
    private int id;

    public ReviewInConsistentHashCode(int id, String content) {
        this.id = id;
        this.content = content;
    }

    private String content;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ReviewInConsistentHashCode review = (ReviewInConsistentHashCode) o;
        return id == review.id && Objects.equals(content, review.content);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
