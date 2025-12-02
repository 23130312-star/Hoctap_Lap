package domain;

import java.util.Calendar;

public class Student {
	private String id;
	private String name;
	private boolean male;
	private Calendar birthDate;
	private String placeOfBirth;
	private String address;
	private String depName;

	public Student(String id, String name) {
		this.id = id;
		this.name = name;
	}

	public Student(String id, String name, boolean male, Calendar birthDate, String placeOfBirth, String address,
			String depName) {
		this.id = id;
		this.name = name;
		this.male = male;
		this.birthDate = birthDate;
		this.placeOfBirth = placeOfBirth;
		this.address = address;
		this.depName = depName;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public boolean isMale() {

		return male;
	}

	public void setMale(boolean male) {
		this.male = male;
	}

	public Calendar getBirthDate() {
		return birthDate;
	}

	public void setBirthDay(Calendar birthDay) {
		this.birthDate = birthDate;
	}

	public String getPlaceOfBirth() {
		return placeOfBirth;
	}

	public void setPlaceOfBirth(String placeOfBirth) {
		this.placeOfBirth = placeOfBirth;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getDepName() {
		return depName;
	}

	public void setDepName(String depName) {
		this.depName = depName;
	}

	public String toString() {
		return this.getId() + ", " + this.getName() + ", " + this.isMale() + ", " + this.getBirthDate().getTime() + ", "
				+ this.getAddress();
	}

}
