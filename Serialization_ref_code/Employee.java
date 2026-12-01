package Serialization_ref_code;

import java.io.Serializable;

public class Employee implements Serializable {

	 int empId;
	 String name;
	 String city;
	 double salary;

	public Employee(int empId, String name, String city, double salary) {
		super();
		this.empId = empId;
		this.name = name;
		this.city = city;
		this.salary = salary;
	}

}
