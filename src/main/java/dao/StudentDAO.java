package dao;

import entity.Student;

import java.util.List;

public interface StudentDAO {
    List<Student> getStudents();

    boolean deleteStudent(Integer stuId);

    boolean insertStudent(Student student);

    boolean updateStudent(Student student);
}
