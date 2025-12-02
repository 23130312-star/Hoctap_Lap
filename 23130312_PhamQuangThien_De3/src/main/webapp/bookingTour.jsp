<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<html>
<head>
<link rel="stylesheet" href="style.css">
</head>
<body>
	<h2>ĐẶT TOUR</h2>
	<form action="bookingTour" method="post">
		<input type="hidden" name="tourId" value="${tour.id}">
		<div class="form-row">
			<label>Họ tên:</label> <input type="text" name="name" required>
		</div>
		<div class="form-row">
			<label>Email:</label> <input type="email" name="email" required>
		</div>
		<div class="form-row">
			<label>Địa chỉ:</label> <input type="text" name="address">
		</div>
		<div class="form-row">
			<label>Điện thoại:</label> <input type="text" name="phone">
		</div>
		<div class="form-row">
			<label>Ngày khởi hành:</label> <input type="text"
				name="departureDate" placeholder="dd/MM/yyyy" required> <label>dd/MM/yyyy</label>
		</div>
		<div class="form-row">
			<label>Số người lớn:</label> <input type="number" name="noAdults"
				min="0" value="1">
		</div>
		<div class="form-row">
			<label>Số trẻ em:</label> <input type="number" name="noChildren"
				min="0" value="0">
		</div>
		<button type="submit" class="button">Gửi</button>
		<button type="submit" class="button">Hủy</button>
	</form>
</body>
</html>