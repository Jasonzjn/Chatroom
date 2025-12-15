package com.example.controller;

import com.example.module.Message;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

@WebFilter(urlPatterns = "/*",filterName = "MessageFilter")
public class MessageFilter implements Filter {
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        chain.doFilter(request,response);
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;
        HttpSession session = req.getSession();
        String username = session.getAttribute("username").toString();
        List<Message> messageList = (List)req.getAttribute("messageList");
        if(messageList!=null){
            messageList.removeIf(message -> (!message.getTo().equals(username))|(message.getTo()==null));
            req.setAttribute("messageList",messageList);
        }

    }
}
