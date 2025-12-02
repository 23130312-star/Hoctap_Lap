<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Chi tiết tour</title>
<link rel="stylesheet" href="css/style.css">
</head>

<body>

<h2 style="color:blue; font-weight:bold;">${tour.description}</h2>

<p>
    <b>Số ngày:</b> ${tour.days}.  
    <b>Phương tiện:</b> Tàu hỏa.  
    <b>Lịch khởi hành:</b> ${tour.departureSchedule}
</p>

<h3 style="font-weight:bold;">Chương trình chi tiết:</h3>

<div class="details-box">
    ${tour.details}
</div>

<br>

<form action="bookingTour" method="get">
    <input type="hidden" name="id" value="${tour.id}">
    <input type="submit" value="Đặt tour" class="btn-submit">
</form>

</body>
</html>
