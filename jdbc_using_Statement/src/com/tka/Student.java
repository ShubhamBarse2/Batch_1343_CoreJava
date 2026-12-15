package com.tka;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class Student {

	public void insertData() throws Exception {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/batch1343", "root", "root");
		Statement s = c.createStatement();
		int checked = s.executeUpdate("insert into student values(35,'Ram','nsk')");
		if (checked > 0) {
			System.out.println("Inserted ... !");
		} else {
			System.out.println("Fail ");
		}
//		c.commit();
		c.close();
	}

	public void deleteData() throws Exception {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/batch1343", "root", "root");
		Statement s = c.createStatement();
		int checked = s.executeUpdate("delete from student where id = 34");
		if (checked > 0) {
			System.out.println("deleted ... !");
		} else {
			System.out.println("Fail ");
		}
//		c.commit();
		c.close();
	}

	public void updateData() throws Exception {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/batch1343", "root", "root");
		Statement s = c.createStatement();
		int checked = s.executeUpdate("update student set city = 'goa' where id = 34");
		if (checked > 0) {
			System.out.println("updated ... !");
		} else {
			System.out.println("Fail ");
		}
//		c.commit();
		c.close();
	}

	public void getAllData() throws Exception {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/batch1343", "root", "root");
		Statement s = c.createStatement();
		ResultSet rs = s.executeQuery("select * from student");
		while (rs.next()) {
			System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getString(3));

		}
		c.close();

	}

	public void getSingleData() throws Exception {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/batch1343", "root", "root");
		Statement s = c.createStatement();
		ResultSet rs = s.executeQuery("select * from student where id = 35");
		while (rs.next()) {
			System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getString(3));

		}
		c.close();
	}
}