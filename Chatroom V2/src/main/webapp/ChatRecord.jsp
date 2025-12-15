<%--
  Created by IntelliJ IDEA.
  User: hh
  Date: 2025/12/1
  Time: 19:19
  To change this template use File | Settings | File Templates.
--%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
    <meta http-equiv="refresh" content="3">
</head>
<body>
    <c:forEach var="msg" items="${sessionScope.messageList}">
        <block>
            <p>user: ${msg.username}</p>
            <p>${msg.time}</p>
            <p>${msg.content}</p>
        </block>
    </c:forEach>
</body>
</html>
