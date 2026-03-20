package test;

import dao.impl.StudentDAOImpl;
import entity.Student;

import java.util.Date;

public class Test_Insert {
    public static void main(String[] args) {
        Student s = new Student("Hương Sơn - Hà Tĩnh",new Date(),"CNTT02","Nguyễn Tuấn Anh",true,0);

        boolean bl = new StudentDAOImpl().insertStudent(s);
        if(bl){
            System.out.println("Thêm mới thành công!");
        }else{
            System.err.println("Thêm mới thất bại");
        }
    }
}
