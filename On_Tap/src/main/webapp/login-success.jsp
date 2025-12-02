<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@page import="beans.User"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<p>You are successfully logged in!</p>
	<p>User: ${user.name}</p>
	<p>Password: ${user.password}</p>
</body>
</html>