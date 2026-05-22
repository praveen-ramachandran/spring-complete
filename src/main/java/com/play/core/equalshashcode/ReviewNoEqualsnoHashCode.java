package com.play.core.equalshashcode;

import java.util.Objects;

public class ReviewNoEqualsnoHashCode {
    private int id;

    public ReviewNoEqualsnoHashCode(int id, String content) {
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


}
