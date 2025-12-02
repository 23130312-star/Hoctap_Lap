package dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.List;
import domain.Student;

class StudentDAOImpl implements StudentDAO {
	public List<Student> all() {
		Connection conn = null;
		List<Student> resultList = new ArrayList<Student>();
		try {
			conn = DatabaseConnection.getConnection();
			Statement stmt = conn.createStatement();
			ResultSet result = stmt.executeQuery("SELECT * FROM STUDENTS;");
			while (result.next()) {
				String studentID = result.getString("STUDENTID");
				String name = result.getString("NAME");
				Boolean male = result.getBoolean("MALE");
				Calendar birthdate = new GregorianCalendar();
				birthdate.setTime(result.getDate("BIRTHDATE"));
				String address = result.getString("ADDRESS");
				String placeOfBirth = result.getString("PLACEOFBIRTH");
				String depName = result.getString("DEPNAME");
				Student student = new Student(studentID, name, male, birthdate, placeOfBirth, address, depName);
				resultList.add(student);
			}
			stmt.close();
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {

			try {
				conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		return resultList;
	}

	public void delete(String id) {
		Connection conn = null;
		try {
			conn = DatabaseConnection.getConnection();
			PreparedStatement preStatement = conn.prepareStatement("DELETE FROM STUDENTS WHERE STUDENTID = ?");
			preStatement.setString(1, id);
			preStatement.executeUpdate();
			preStatement.close();
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			try {
				conn.close();
			} catch (SQLException ignored) {
			}
		}
	}

	public void insert(Student student) {
		Connection conn = null;
		try {
			conn = DatabaseConnection.getConnection();
			PreparedStatement preStatement = conn.prepareStatement("INSERT INTO STUDENTS VALUES(?, ?, ?, ?, ?, ?, ?)");
			preStatement.setString(1, student.getId());
			preStatement.setString(2, student.getName());
			preStatement.setBoolean(3, student.isMale());
			preStatement.setDate(4, new Date(student.getBirthDate().getTimeInMillis()));
			preStatement.setString(5, student.getPlaceOfBirth());
			preStatement.setString(6, student.getAddress());
			preStatement.setString(7, student.getDepName());
			preStatement.executeUpdate();
			preStatement.close();
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			try {
				conn.close();
			} catch (SQLException ignored) {
			}
		}
	}

	public void update(Student student) {
		Connection conn = null;
		try {
			conn = DatabaseConnection.getConnection();
			conn.setAutoCommit(false);
			PreparedStatement preStatement = conn.prepareStatement("DELETE FROM STUDENTS WHERE STUDENTID = ?");
			preStatement.setString(1, student.getId());
			preStatement.executeUpdate();

			preStatement = conn.prepareStatement("INSERT INTO STUDENTS VALUES(?, ?, ?, ?, ?, ?, ?)");
			preStatement.setString(1, student.getId());
			preStatement.setString(2, student.getName());
			preStatement.setBoolean(3, student.isMale());
			preStatement.setDate(4, new Date(student.getBirthDate().getTimeInMillis()));
			preStatement.setString(5, student.getPlaceOfBirth());
			preStatement.setString(6, student.getAddress());
			preStatement.setString(7, student.getDepName());
			preStatement.executeUpdate();
			conn.commit();
		} catch (SQLException e) {
			try {
				conn.rollback();
			} catch (SQLException e1) {
				e1.printStackTrace();
			}
		} finally {
			try {
				conn.close();
			} catch (SQLException ignored) {
			}
		}
	}

	public Student findById(String id) {
		Connection conn = null;
		Student student = null;
		try {
			conn = DatabaseConnection.getConnection();
			Statement stmt = conn.createStatement();
			ResultSet result = stmt.executeQuery("SELECT * FROM STUDENTS WHERE STUDENTID = '" + id + "'");
			if (result.next()) {
				String name = result.getString("NAME");
				Boolean male = result.getBoolean("MALE");
				Calendar birthday = new GregorianCalendar();
				birthday.setTime(result.getDate("BIRTHDATE"));
				String address = result.getString("ADDRESS");
				String placeOfBirth = result.getString("PLACEOFBIRTH");
				String depName = result.getString("DEPNAME");
				student = new Student(id, name, male, birthday, placeOfBirth, address, depName);
			}
			stmt.close();
		} catch (SQLException e) {
			e.printStackTrace();
			return null;
		} finally {
			try {
				conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		return student;
	}
}
