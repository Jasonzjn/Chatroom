<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Chatroom</title>
</head>
<body>
    <block>
        <iframe name="ChatRecord" src="Chatroom_Servlet" height="300" >
        </iframe>
    </block>
    <form action="Chatroom_Servlet" method="post">
        <label>Input Content Here
            <textarea name="content" rows="5" cols="50" required></textarea>
            <input type="submit" name="submit" value="发送">
        </label>
    </form>
</body>
</html>