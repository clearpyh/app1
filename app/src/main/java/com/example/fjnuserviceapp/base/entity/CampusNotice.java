// app/src/main/java/com/example/fjnuserviceapp/base/entity/CampusNotice.java
package com.example.fjnuserviceapp.base.entity;

import java.io.Serializable;

public class CampusNotice implements Serializable {
    private String id;
    private String title;
    private String content;
    private long time;

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public long getTime() { return time; }
    public void setTime(long time) { this.time = time; }
}