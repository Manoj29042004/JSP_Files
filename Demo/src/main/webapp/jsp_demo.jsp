<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login Page</title>
</head>
<body>

<%
String error = (String) session.getAttribute("err_msg");

if(error != null) {
%>
    <p style="color:red;"><%= error %></p>
<%
    session.removeAttribute("err_msg");  
}
%>

<form action="ok.jsp" method="post">

<label>Email:</label>
<input type="text" name="email" required><br><br>

<label>Password:</label>
<input type="password" name="password" required><br><br>

<input type="submit" value="Login">

</form>

</body>
</html>