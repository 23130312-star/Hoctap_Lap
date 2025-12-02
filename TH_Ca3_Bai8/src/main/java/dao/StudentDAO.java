package dao;

import java.util.List;
import domain.Student;

public interface StudentDAO {
	public List<Student> all();

	public void insert(Student student);

	public void update(Student student);

	public void delete(String id);

	public Student findById(String id);
}
