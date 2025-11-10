<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>LOGIN</title>
<style>
body{
background-color:lightpink;
}
.error-message{
color:red;
font-weight:bold;
margin-top:10px;
}
</style>
</head>
<body>

<%
String errorMessage=(String) request.getAttribute("errorMessage");
if(errorMessage!=null){
%>
	<p class="error-message"><%= errorMessage %></p>
<% 
}
%>
<form action="LoginServlets" method="post">
<center>
<h2 style="color:purple">Login Page</h2>

Email:<input type="text" placeholder="Enter your email" name="email"><br><br>
Password:<input type="text" placeholder="Enter your password" name="password"><br><br>
<input type="submit" value="login"><br><br>
</form>
<p>New User?
<a href="register.jsp">Register Here!</a>
</p>
</center>
</body>
</html>