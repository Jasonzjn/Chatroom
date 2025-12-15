package com.example.module;

import java.io.Serializable;
import java.util.Date;
import java.sql.Time;

public class Message implements Serializable {
    private String username;
    private Date time;
    private String content;
    public Message(){

    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public java.util.Date getTime() {
        return time;
    }

    public void setTime(Date time) {
        this.time = time;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}
