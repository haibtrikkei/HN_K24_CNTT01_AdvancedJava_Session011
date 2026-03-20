package entity;

import java.util.Date;

public class Student {
    private Integer stuId;
    private String fullName;
    private Boolean gender;
    private Date birthday;
    private String address;
    private String className;

    public Student() {
    }

    public Student(String address, Date birthday, String className, String fullName, Boolean gender, Integer stuId) {
        this.address = address;
        this.birthday = birthday;
        this.className = className;
        this.fullName = fullName;
        this.gender = gender;
        this.stuId = stuId;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Date getBirthday() {
        return birthday;
    }

    public void setBirthday(Date birthday) {
        this.birthday = birthday;
    }

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public Boolean getGender() {
        return gender;
    }

    public void setGender(Boolean gender) {
        this.gender = gender;
    }

    public Integer getStuId() {
        return stuId;
    }

    public void setStuId(Integer stuId) {
        this.stuId = stuId;
    }

    @Override
    public String toString() {
        return "Student{" +
                "address='" + address + '\'' +
                ", stuId=" + stuId +
                ", fullName='" + fullName + '\'' +
                ", gender=" + gender +
                ", birthday=" + birthday +
                ", className='" + className + '\'' +
                '}';
    }
}
