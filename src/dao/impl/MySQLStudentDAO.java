package dao.impl;

import dao.StudentDAO;
import model.Student;
import util.DBConnection;

import java.sql.*;
import java.util.*;

public class MySQLStudentDAO implements StudentDAO {

	@Override
	public void addStudent(Student s) throws Exception {
	    String sql = "INSERT INTO student VALUES (?, ?, ?, ?, ?)";

	    try (Connection con = DBConnection.getConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {

	        ps.setInt(1, s.getId());
	        ps.setString(2, s.getName());
	        ps.setString(3, s.getEmail());
	        ps.setInt(4, s.getAge());
	        ps.setString(5, s.getMobile());

	        ps.executeUpdate();
	    }
	}

    @Override
    public List<Student> getAllStudents() throws Exception {
        Connection con = DBConnection.getConnection();
        String sql = "SELECT * FROM student";
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        List<Student> list = new ArrayList<>();

        while (rs.next()) {
            list.add(new Student(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("email"),
                    rs.getInt("age"),
                    rs.getString("mobile")
            ));
        }

        con.close();
        return list;
    }

    @Override
    public void updateStudent(Student s) throws Exception {
        Connection con = DBConnection.getConnection();
        String sql = "UPDATE student SET name=?, email=?, age=?, mobile=? WHERE id=?";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, s.getName());
        ps.setString(2, s.getEmail());
        ps.setInt(3, s.getAge());
        ps.setString(4, s.getMobile());
        ps.setInt(5, s.getId());

        ps.executeUpdate();
        con.close();
    }

    @Override
    public void deleteStudent(int id) throws Exception {
        Connection con = DBConnection.getConnection();
        String sql = "DELETE FROM student WHERE id=?";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);
        ps.executeUpdate();
        con.close();
    }
}