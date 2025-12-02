package servlets;

import java.io.IOException;

import beans.SurveyData;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/SurveyProcess")
public class SurveyServletController extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		response.setContentType("text/html");
		// Lấy context của ứng dụng (phạm vi application)
		ServletContext context = getServletContext();

		// Thử lấy đối tượng surveyData đã tồn tại trong application
		SurveyData data = (SurveyData) context.getAttribute("surveyData");

		// Nếu chưa có thì tạo mới và lưu vào phạm vi application
		if (data == null) {
			data = new SurveyData();
			context.setAttribute("surveyData", data);
		}
		// Đọc dữ liệu "nghe" người dùng chọn
		String nghe = request.getParameter("nghe");
		// Tăng số người bình chọn nghề yêu thích nghe
		data.increasingValue(nghe);

		// Chuyển tới trang result.jsp để hiển thị kết quả
		response.sendRedirect("result.jsp");
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}
}
