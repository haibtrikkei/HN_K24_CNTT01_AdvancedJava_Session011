package dao.impl;

import dao.StudentDAO;
import db.DBUtility;
import entity.Student;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAOImpl implements StudentDAO {
    @Override
    public List<Student> getStudents() {
        List<Student> students = new ArrayList<>();
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;

        conn = DBUtility.getConnection();
        try {
            stmt = conn.createStatement();
            String sql = "select * from students";

            rs = stmt.executeQuery(sql);

            while (rs.next()) {
                Student student = new Student();
                student.setStuId(rs.getInt("student_id"));
                student.setFullName(rs.getString("full_name"));
                student.setGender(rs.getBoolean("gender"));
                student.setBirthday(rs.getDate("birthday"));
                student.setAddress(rs.getString("address"));
                student.setClassName(rs.getString("class_name"));
                students.add(student);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DBUtility.closeAll(conn, stmt, rs);
        }
        return students;
    }

    @Override
    public boolean deleteStudent(Integer stuId) {
        boolean bl = false;

        Connection conn = null;
        Statement stmt = null;

        conn = DBUtility.getConnection();
        try {
            stmt = conn.createStatement();
            String sql = "delete from students where student_id=" + stuId;

            int i = stmt.executeUpdate(sql);
            if(i>0){
                bl = true;
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DBUtility.closeAll(conn, stmt, null);
        }

        return bl;
    }

    @Override
    public boolean insertStudent(Student student) {
        boolean bl = false;

        Connection conn = null;
        Statement stmt = null;

        conn = DBUtility.getConnection();
        try {
            stmt = conn.createStatement();
            String sql = "insert into students(full_name,gender,birthday,address,class_name) values (";
            sql += "'"+student.getFullName()+"',"+student.getGender()+",'"+new Date(student.getBirthday().getTime())+"',";
            sql +="'"+student.getAddress()+"','"+student.getClassName()+"')";

            int i = stmt.executeUpdate(sql);
            if(i>0){
                bl = true;
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DBUtility.closeAll(conn, stmt, null);
        }

        return bl;
    }

    @Override
    public boolean updateStudent(Student student) {
        boolean bl = false;

        Connection conn = null;
        Statement stmt = null;

        conn = DBUtility.getConnection();
        try {
            stmt = conn.createStatement();
            String sql = "update students set full_name='"+student.getFullName()+"',gender="+student.getGender();
            sql += "',birthday='"+new Date(student.getBirthday().getTime())+"',address='"+student.getAddress();
            sql +="',class_name='"+student.getClassName()+"' where student_id="+student.getStuId();

            int i = stmt.executeUpdate(sql);
            if(i>0){
                bl = true;
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DBUtility.closeAll(conn, stmt, null);
        }

        return bl;
    }
}
