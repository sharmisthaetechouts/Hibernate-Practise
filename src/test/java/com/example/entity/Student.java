package com.example.entity;

import java.util.List;
import javax.persistence.*;

@Entity
@Table(name = "student_2026")
public class Student {

    @Id
    private int id;

    private String name;
    private double marks;

    // ===== OneToOne =====
    @OneToOne
    @JoinColumn(name = "address_id")
    private Address address;

    // ===== ManyToOne =====
    @ManyToOne
    @JoinColumn(name = "dept_id")
    private Department department;

    // ===== ManyToMany =====
    @ManyToMany
    @JoinTable(
        name = "student_course",
        joinColumns = @JoinColumn(name = "student_id"),
        inverseJoinColumns = @JoinColumn(name = "course_id")
    )
    private List<Course> courses;

    public Student() {}

    // Getters & Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getMarks() { return marks; }
    public void setMarks(double marks) { this.marks = marks; }

    public Address getAddress() { return address; }
    public void setAddress(Address address) { this.address = address; }

    public Department getDepartment() { return department; }
    public void setDepartment(Department department) { this.department = department; }

    public List<Course> getCourses() { return courses; }
    public void setCourses(List<Course> courses) { this.courses = courses; }
}