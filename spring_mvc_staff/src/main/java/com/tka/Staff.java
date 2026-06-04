package com.tka;

import org.springframework.stereotype.Component;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity   ////hiiiiii
@Component
public class Staff {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int staffId;

    String name;
    int age;
    String email;
    String department;
    double salary;
    String mobile;

    String username;
    String password;

    public Staff() {

    }

    public Staff(String name, int age, String email,
            String department, double salary,
            String mobile, String username,
            String password) {

        this.name = name;
        this.age = age;
        this.email = email;
        this.department = department;
        this.salary = salary;
        this.mobile = mobile;
        this.username = username;
        this.password = password;
    }

    public int getStaffId() {
        return staffId;
    }

    public void setStaffId(int staffId) {
        this.staffId = staffId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public String toString() {
        return "Staff [staffId=" + staffId +
                ", name=" + name +
                ", age=" + age +
                ", email=" + email +
                ", department=" + department +
                ", salary=" + salary +
                ", mobile=" + mobile +
                ", username=" + username +
                ", password=" + password + "]";
    }

}