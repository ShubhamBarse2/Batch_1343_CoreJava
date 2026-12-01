package Serialization_ref_code;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class Deserialization_Process {

	public static void main(String[] args) throws IOException, ClassNotFoundException {

		FileInputStream file = new FileInputStream("C:/java material/employeeData.txt");
		ObjectInputStream obj = new ObjectInputStream(file);

		Employee o = (Employee) obj.readObject();

		System.out.println(o.empId + "  " + o.name + "  " + o.city + "   " + o.salary);

		obj.close();
		file.close();

	}
}
