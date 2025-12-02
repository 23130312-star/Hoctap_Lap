<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>List of Students</title>
</head>
<body>
	<h1>DANH SÁCH SINH VIÊN</h1>
	<table>
		<tr>
			<th>Mã SV</th>
			<th>Họ tên</th>
			<th>Ngày sinh</th>
		</tr>
		<c:forEach var="student" items="${students}">
			<tr>
				<td>
					<!-- Tạo liên kết url của servlet StudentDetailServlet là /studentDetail
và truyền tham số stuId là Mã SV để hiển thị chi tiết sinh viên
--> <a href="studentDetail?stuId=${student.id}">${student.id}</a>
				</td>
				<td>
					<!-- Your code: Hiển thị tên Sinh Viên -->
				</td>
				<td>
					<!-- Your code: Hiển thị ngày sinh của SV theo định dạng dd/MM/yyyy -->
				</td>
			</tr>
		</c:forEach>
	</table>
</body>
</html>