package beans;

import java.util.ArrayList;
import java.util.List;

public class TourService {
	private static List<Tour> tours = new ArrayList<>();
	private static List<Customer> customers = new ArrayList<>();
	private static List<Booking> bookings = new ArrayList<>();

	static {
        // Tạo tour mẫu đúng đề bài
        Tour t1 = new Tour();
        t1.setId(1);
        t1.setDescription("PHÚ QUỐC (Khuyến mãi mùa hè)");
        t1.setDays("3 ngày 2 đêm");
        t1.setDepartureSchedule("Hằng ngày");
        t1.setPrice(1595000);
        t1.setDetails("""
        		Ngày 01: PHỔ BIẾN…
        		Nội dung chi tiết ở đây…
        		""");
        t1.setDetails("""
        		\tNgày 02: PHỔ BIẾN…
        		Nội dung chi tiết ở đây…
        		""");
        Tour t2 = new Tour();
        t2.setId(2);
        t2.setDescription("NHA TRANG");
        t2.setDays("2 ngày 2 đêm");
        t2.setDepartureSchedule("Tối thứ 6 và CN");
        t2.setPrice(1540000);
        t2.setDetails("""
        		Ngày 01: PHỔ BIẾN…
        		Nội dung chi tiết ở đây…
        		
        		
        		\tNgày 02: PHỔ BIẾN…
        		Nội dung chi tiết ở đây…
        		
        		""");

        tours.add(t1);
        tours.add(t2);
    }

	public List<Tour> getAllTours() {
		return tours;
	}

	public Tour getTour(long id) {
		for (Tour t : tours) {
			if (t.getId() == id) {
				return t;
			}
		}
		return null;
	}

	public void saveCustomer(Customer customer) {
		customers.add(customer);
		System.out.println("Customer saved!");
	}

	public void saveBooking(Booking booking) {
		bookings.add(booking);
		System.out.println("Booking saved!");
	}
}
