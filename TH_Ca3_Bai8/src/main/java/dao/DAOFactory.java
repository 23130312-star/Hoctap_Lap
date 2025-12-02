package dao;

public class DAOFactory {
	private static DAOFactory instance = new DAOFactory();

	public static DAOFactory getInstance() {
		return instance;
	}

	public StudentDAO getStudentDAO() {
		return new StudentDAOImpl();
	}
}
