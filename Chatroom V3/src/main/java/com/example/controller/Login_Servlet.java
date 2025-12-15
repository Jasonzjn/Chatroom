package com.example.controller;
import java.io.*;
import java.util.List;

import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
@WebServlet(name = "LoginServlet", value = "/Login_Servlet")
public class Login_Servlet extends HttpServlet{
    public void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {
        if(verify(req)){
            HttpSession session = req.getSession();
            session.setAttribute("username",req.getParameter("username"));
            List<String> userList = (List)getServletContext().getAttribute("userList");
            userList.add(req.getParameter("username"));
            getServletContext().setAttribute("userList",userList);
            res.sendRedirect("Chatroom.jsp");
        }
        else{
            res.sendRedirect("Login_Failed.jsp");
        }
    }
    protected boolean verify(HttpServletRequest req){
        //verify log-in, not implemented(database)
        //pass return true
        //not pass return false
        return true;
    }
}
