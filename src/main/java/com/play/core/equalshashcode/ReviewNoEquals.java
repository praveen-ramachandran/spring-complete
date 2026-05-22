package com.play.core.equalshashcode;

import java.util.Objects;

public class ReviewNoEquals {
    private int id;

    public ReviewNoEquals(int id, String content) {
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
    public int hashCode() {
        return Objects.hash(id, content);
    }
}
