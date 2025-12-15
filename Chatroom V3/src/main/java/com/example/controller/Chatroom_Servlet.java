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
    }
    public void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        RequestDispatcher dispatcher1 = req.getRequestDispatcher("ChatRecord.jsp");
        //RequestDispatcher dispatcher2 = req.getRequestDispatcher("Chatroom.jsp");
        List<Message> messageList = (List<Message>)getServletContext().getAttribute("messageList");
        req.getSession().setAttribute("messageList",messageList);
        List<String> userList = (List<String>)getServletContext().getAttribute("userList");
        req.setAttribute("userList",userList);
        //dispatcher1.include(req,res);
        dispatcher1.forward(req,res);
        //dispatcher2.include(req,res);
    }
    public void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException,IOException{
        ServletContext context = getServletContext();
        HttpSession session = req.getSession();
        List<Message> messageList = (List<Message>)context.getAttribute("messageList");
        Message newMessage = new Message();
        newMessage.setUsername(session.getAttribute("username").toString());
        newMessage.setContent(req.getParameter("content"));
        newMessage.setTime(new Date());
        if(req.getAttribute("to")!=null){
            newMessage.setTo(req.getAttribute("to").toString());
        }
        else{
            newMessage.setTo(null);
        }
        messageList.add(newMessage);
        context.setAttribute("messageList",messageList);
        RequestDispatcher dispatcher = req.getRequestDispatcher("Chatroom.jsp");
        dispatcher.forward(req,res);
    }
}
