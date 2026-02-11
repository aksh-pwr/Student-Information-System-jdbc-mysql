package com.ak.studentmamagement.service;

import java.util.List;

import com.ak.studentmanagement.dao.StudentDAO;
import com.ak.studentmanagement.model.Student;

public class StudentService {
	
	private StudentDAO dao = new StudentDAO();

    public void addStudent(Student s) throws Exception {
        dao.addStudent(s);
    }

    public List<Student> getAllStudents() throws Exception {
        return dao.getAllStudents();
    }

    public void updateEmail(int id, String email) throws Exception {
        dao.updateStudentEmail(id, email);
    }

    public void deleteStudent(int id) throws Exception {
        dao.deleteStudent(id);
    }
}