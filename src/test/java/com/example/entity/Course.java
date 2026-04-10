package com.example.entity;

import java.util.List;
import javax.persistence.*;

@Entity
@Table(name = "course_2026")
public class Course {

    @Id
    private int id;

    private String title;

    @ManyToMany(mappedBy = "courses")
    private List<Student> students;

    public Course() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public List<Student> getStudents() { return students; }
    public void setStudents(List<Student> students) { this.students = students; }
}