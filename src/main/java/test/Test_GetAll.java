package test;

import dao.impl.StudentDAOImpl;
import entity.Student;

import java.util.List;

public class Test_GetAll {
    public static void main(String[] args) {
        List<Student> students = new StudentDAOImpl().getStudents();
        for (Student student : students) {
            System.out.println(student);
        }
    }
}
