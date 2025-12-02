<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@page import="beans.Tour,beans.TourService"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Danh sach tour</title>
<link rel="stylesheet" href="style.css">
</head>
<body>
	<div class="title">Các Chương trình DU LỊCH</div>

	<table class="tour-table">
		<tr>
			<th>Chương trình</th>
			<th>Lịch Khởi hành</th>
			<th>Giá</th>
			<th>Đặt</th>
		</tr>

		<c:forEach items="${tours}" var="t" varStatus="st">
			<tr class="${st.index % 2 == 0 ? 'row1' : 'row2'}">
				<td><a href="tourDetails?id=${t.id}"
					style="font-weight: bold; color: blue;">${t.description}</a><br>
					${t.days}</td>
				<td>${t.departureSchedule}</td>
				<td class="price">${t.price}</td>
				<td>
					<form action="bookingTour" method="get">
						<input type="hidden" name="id" value="${t.id}"> <input
							type="submit" value="Đặt" class="btn-dat">
					</form>
				</td>
			</tr>
		</c:forEach>

	</table>
</body>
</html>
