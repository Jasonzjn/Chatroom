<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Chatroom</title>
    <link rel="stylesheet" type="text/css" href="simpleStyle.css">
</head>
<body>
    <block>
        <iframe name="ChatRecord" src="Chatroom_Servlet" height="300" >
        </iframe>
    </block>
    <form action="Chatroom_Servlet" method="post">
        <label>Input Content Here
            <select name="to">
                <option value="" selected>everyone</option>
                <c:forEach var="username" items="${requestScope.userList}">
                    <option>${username}</option>
                </c:forEach>
            </select>
            <textarea name="content" rows="5" cols="50" required></textarea>
            <input type="submit" name="submit" value="发送">
        </label>
    </form>
</body>
</html>