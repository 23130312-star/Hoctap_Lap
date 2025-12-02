package servlet;

import java.io.IOException;

import beans.QuizTest;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.Conclusion;
@WebServlet("/QuizCareerTestServlet")
public class QuizCareerTestServlet extends HttpServlet {
	static final long serialVersionUID = 1L;

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		HttpSession session = request.getSession();
		QuizTest quizTest = (QuizTest) session.getAttribute("quizTest");

		String nextPage = "done.jsp";
		if (request.getParameter("next") != null) {
			int choose;
			try {
				choose = Integer.parseInt(request.getParameter("choose"));
			} catch (NumberFormatException e) {
				choose = -1;
			}
			if (choose == -1) {
				nextPage = "again.jsp";
			} else {
				quizTest.nextAction(choose);
				if (quizTest.hasMoreQuestions()) {
					quizTest.nextQuestion();
				} else {
					Conclusion conclusion = quizTest.getConclusionWhenDone();
					request.setAttribute("conclusion", conclusion);
					nextPage = "done.jsp";
				}
			}
		}
		if (request.getParameter("startAgain") != null) {
			quizTest.reset();
		}
		request.getRequestDispatcher(nextPage).forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		doGet(request, response);
	}
}
