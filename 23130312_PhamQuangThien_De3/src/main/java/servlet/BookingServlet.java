package servlet;

import java.io.IOException;
import java.text.SimpleDateFormat;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import beans.Booking;
import beans.Customer;
import beans.TourService;
@WebServlet("/bookingTour")
public class BookingServlet extends HttpServlet {
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		long id = Long.parseLong(request.getParameter("id"));
		TourService service = new TourService();

		request.setAttribute("tour", service.getTour(id));

		request.getRequestDispatcher("bookingTour.jsp").forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		request.setCharacterEncoding("UTF-8");

		TourService service = new TourService();

		// Customer
		Customer c = new Customer();
		c.setName(request.getParameter("name"));
		c.setEmail(request.getParameter("email"));
		c.setAddress(request.getParameter("address"));
		c.setPhone(request.getParameter("phone"));
		service.saveCustomer(c);

		// Booking
		Booking b = new Booking();
		b.setCustomer(c);
		b.setNoAdults(Integer.parseInt(request.getParameter("noAdults")));
		b.setNoChildren(Integer.parseInt(request.getParameter("noChildren")));

		try {
			b.setDepartuteDate(new SimpleDateFormat("dd/MM/yyyy").parse(request.getParameter("departureDate")));
		} catch (Exception e) {
		}

		long tourId = Long.parseLong(request.getParameter("tourId"));
		b.setTour(service.getTour(tourId));

		service.saveBooking(b);

		request.setAttribute("customer", c);
		request.setAttribute("booking", b);

		request.getRequestDispatcher("confirm.jsp").forward(request, response);
	}
}
