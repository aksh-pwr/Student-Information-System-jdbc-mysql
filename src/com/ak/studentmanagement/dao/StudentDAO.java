package com.ak.studentmanagement.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.ak.studentmanagement.config.DBConnectionPool;
import com.ak.studentmanagement.model.Student;

public class StudentDAO {
	
	// INSERT
    public void addStudent(Student s) throws Exception {
        String sql = "INSERT INTO students(student_id,first_name,last_name,email,department,enrollment_date) VALUES(?,?,?,?,?,?)";

        try (Connection con = DBConnectionPool.getDataSource().getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, s.getStudentId());
            ps.setString(2, s.getFirstName());
            ps.setString(3, s.getLastName());
            ps.setString(4, s.getEmail());
            ps.setString(5, s.getDepartment());
            ps.setDate(6, s.getEnrollmentDate());

            ps.executeUpdate();
            System.out.println("Student Inserted Successfully");
        }
    }

    // SELECT
    public List<Student> getAllStudents() throws Exception {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT * FROM students";

        try (Connection con = DBConnectionPool.getDataSource().getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Student s = new Student();
                s.setId(rs.getInt("id"));
                s.setStudentId(rs.getString("student_id"));
                s.setFirstName(rs.getString("first_name"));
                s.setLastName(rs.getString("last_name"));
                s.setEmail(rs.getString("email"));
                s.setDepartment(rs.getString("department"));
                s.setEnrollmentDate(rs.getDate("enrollment_date"));
                list.add(s);
            }
        }
        return list;
    }

    // UPDATE
    public void updateStudentEmail(int id, String email) throws Exception {
        String sql = "UPDATE students SET email=? WHERE id=?";

        try (Connection con = DBConnectionPool.getDataSource().getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setInt(2, id);
            ps.executeUpdate();
            System.out.println("Student Updated Successfully");
        }
    }

    // DELETE
    public void deleteStudent(int id) throws Exception {
        String sql = "DELETE FROM students WHERE id=?";

        try (Connection con = DBConnectionPool.getDataSource().getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Student Deleted Successfully");
        }
    }
}