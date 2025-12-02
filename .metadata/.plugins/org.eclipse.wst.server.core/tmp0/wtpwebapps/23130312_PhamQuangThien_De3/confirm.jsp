<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Confirm</title>
<link rel="stylesheet" href="style.css">
</head>
<body>
	<h2>XÁC NHẬN THÔNG TIN</h2>

	<p>Họ tên: ${customer.name}</p>
	<p>Email: ${customer.email}</p>
	<p>Điện thoại: ${customer.phone}</p>
	<p>Tour: ${booking.tour.description}</p>
	<p>Ngày đi: ${booking.departuteDate}</p>
	<p>Số người lớn: ${booking.noAdults}</p>
	<p>Số trẻ em: ${booking.noChildren}</p>

	<form method="post" action="confirm">
		<button type="submit">Xác nhận</button>
	</form>

</body>
</html>