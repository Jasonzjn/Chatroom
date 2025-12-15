package com.example.module;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;
import java.sql.Time;
@Data
@AllArgsConstructor
public class Message implements Serializable {
    private String username;
    private Date time;
    private String content;
    private String to;
    public Message(){

    }
}
