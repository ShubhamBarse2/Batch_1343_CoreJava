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
		PreparedStatement ps = c.prepareStatement("insert into student(id,name,city)values(?,?,?)");
		ps.setInt(1, 145);
		ps.setString(2, "om");
		ps.setString(3, "nagpur");
		int checked = ps.executeUpdate();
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
		PreparedStatement ps = c.prepareStatement("delete from student where id = ?");
		ps.setInt(1, 145);
		int checked = ps.executeUpdate();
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
		PreparedStatement ps = c.prepareStatement("update student set city = ?, name = ? where id = ?");
		ps.setString(1, "mumbai");
		ps.setString(2, "sahil");
		ps.setInt(3, 124);
		int checked = ps.executeUpdate();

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
		PreparedStatement ps = c.prepareStatement("select * from student");
		ResultSet rs = ps.executeQuery();
		while (rs.next()) {
			System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getString(3));

		}
		c.close();

	}

	public void getSingleData() throws Exception {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/batch1343", "root", "root");
		PreparedStatement ps = c.prepareStatement("select * from student where id = ?");
		ps.setInt(1, 35);
		ResultSet rs = ps.executeQuery();
		while (rs.next()) {
			System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getString(3));

		}
		c.close();
	}

//	public void createTable() throws Exception {
//		Class.forName("com.mysql.cj.jdbc.Driver");
//		Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/batch1343", "root", "root");
//		PreparedStatement ps = c.prepareStatement("create table employee(id int,name varchar(60),city varchar(90))");
//		boolean bool = ps.execute();
//		if (bool) {
//			System.out.println("created");
//		} else {
//			System.out.println("Not created ");
//		}
//		c.close();
//	}

}
