package Yahya_1242481;

import java.io.Serializable;

public abstract class Beneficiary implements Comparable<Beneficiary>, Serializable {
	private long id;
	private String name, city;
	public abstract String getType();
	
	public Beneficiary(long id, String name, String city) {
		if (name == null || name.isBlank() || city == null || city.isBlank()) throw new IllegalArgumentException("Enter a valid inputs");
		setId(id);
		setName(name);
		setCity(city);
	}



	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	@Override
	public boolean equals(Object obj) {
		if (!(obj instanceof Beneficiary)) return false;
		return this.id == ((Beneficiary)obj).id;
	}
	@Override
	public String toString() {
		return this.getType()+","+id+","+name+","+city;
	}
	
}
