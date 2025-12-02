<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
	<%@ page import="model.Question" %>
<!DOCTYPE html>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=utf-8">
<title>Career Test</title>
</head>
<body>
	<jsp:useBean id="quizTest" class="beans.QuizTest" scope="session" />
	<%
	Question currentQuestion = quizTest.getCurrentQuestion();
	%>
	<b>Câu hỏi <%=quizTest.getCurrentQuestionIndex() + 1%>:
	</b>
	</br>
	<p><%=currentQuestion.getContent()%>
	<form method="post" action="QuizCareerTestServlet">
		<%
		for (int i = 0; i < currentQuestion.getOptions().length; i++) {
		%>
		<p>
			<input type="radio" value="<%=i%>" name="choose">
			<%=currentQuestion.getOptions()[i].getContent()%>
			<%
			}
			%>
		
		<p>
			<input type="submit" value="Next" name="next">
	</form>
</body>
</html>