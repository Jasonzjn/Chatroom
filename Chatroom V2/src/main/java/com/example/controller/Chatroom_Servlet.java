package com.example.controller;

import java.io.*;
import java.sql.Time;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.example.module.Message;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
@WebServlet(name = "ChatroomServlet", value = "/Chatroom_Servlet")
public class Chatroom_Servlet extends HttpServlet{
    @Override
    public void init() throws ServletException {
        super.init();
        ServletContext context = getServletContext();
        List<Message> messageList = new ArrayList<>();
        Message initMsg = new Message();
        initMsg.setContent("Welcome to the Chatroom");
        initMsg.setUsername("Chatroom");
        initMsg.setTime(new Date());
        messageList.add(initMsg);
        context.setAttribute("messageList",messageList);
    }
    public void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        RequestDispatcher dispatcher = req.getRequestDispatcher("ChatRecord.jsp");
        List<Message> messageList = (List<Message>)getServletContext().getAttribute("messageList");
        req.getSession().setAttribute("messageList",messageList);
        dispatcher.forward(req,res);
    }
    public void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException,IOException{
        ServletContext context = getServletContext();
        HttpSession session = req.getSession();
        List<Message> messageList = (List<Message>)context.getAttribute("messageList");
        Message newMessage = new Message();
        newMessage.setUsername(session.getAttribute("username").toString());
        newMessage.setContent(req.getParameter("content"));
        newMessage.setTime(new Date());
        messageList.add(newMessage);
        context.setAttribute("messageList",messageList);
        RequestDispatcher dispatcher = req.getRequestDispatcher("Chatroom.jsp");
        dispatcher.forward(req,res);
    }
}
