package com.example.entity;

import java.util.List;

import javax.persistence.*;

@Entity
public class Department {

    @Id
    private int id;
    private String name;
    
    public Department() {}


    public int getId() {
		return id;
	}



	public void setId(int id) {
		this.id = id;
	}



	public String getName() {
		return name;
	}



	public void setName(String name) {
		this.name = name;
	}



	@OneToMany(mappedBy = "department")
    private List<Student> students;
}
