package com.example.controller;

import com.example.module.Message;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpSessionListener;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@WebListener
public class Listeners extends HttpServlet implements ServletContextListener, HttpSessionListener {
    public void contextInitialized(ServletContextEvent sce){
        ServletContext context = sce.getServletContext();
        List<Message> messageList = new ArrayList<>();
        Message initMsg = new Message();
        initMsg.setContent("Welcome to the Chatroom");
        initMsg.setUsername("Chatroom");
        initMsg.setTo(null);
        initMsg.setTime(new Date());
        messageList.add(initMsg);
        context.setAttribute("messageList",messageList);
        List<String> userList = new ArrayList<>();
        context.setAttribute("userList",userList);
    }
}
