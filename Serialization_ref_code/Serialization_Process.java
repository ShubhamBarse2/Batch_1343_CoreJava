package Serialization_ref_code;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class Serialization_Process {

	public static void main(String[] args) throws IOException {

		Employee emp = new Employee(124, "Shyam", "nsk", 38000);

//		create 

		FileOutputStream file = new FileOutputStream("C:/java material/empData.txt");
		ObjectOutputStream obj = new ObjectOutputStream(file);

		obj.writeObject(emp);

		System.out.println("File generated succeessfully ... ! ");

		obj.close();
		file.close();

	}
}
