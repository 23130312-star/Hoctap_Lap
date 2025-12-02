package control;

import java.io.IOException;
import java.util.List;

import dao.DAOFactory;
import dao.StudentDAO;
import domain.Student;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/studentList")
public class StudentListController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// Tạo StudentDAO
		StudentDAO studentDAO = DAOFactory.getInstance().getStudentDAO();
		// Your code: Dùng studentDAO đọc danh sách sinh viên từ CSDL vào biến students
		List<Student> students = studentDAO.all();
		if (students.isEmpty()) {
			request.setAttribute("message", "Không có sinh viên nào trong danh sách.");
		}
		// Your code: Đặt danh sach sinh viên students vào request với tên students
		request.setAttribute("students", students);
		// Your code: chuyển tới trang /WEB-INF/views/studentList.jsp
		request.getRequestDispatcher("/WEB-INF/views/studentList.jsp").forward(request, response);

	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		doGet(request, response);

	}
}
