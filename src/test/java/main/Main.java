package main;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;

import com.example.entity.*;
import utility.HibernateUtil;

public class Main {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        session.beginTransaction();

   
        Department dept = new Department();
        dept.setId(1);
        dept.setName("CSE");


        Address addr = new Address();
        addr.setId(101);
        addr.setCity("Hyderabad");
        addr.setState("Telangana");

      
        Course c1 = new Course();
        c1.setId(201);
        c1.setTitle("Java");

        Course c2 = new Course();
        c2.setId(202);
        c2.setTitle("DBMS");

      
        Student s = new Student();
        s.setId(1);
        s.setName("Sharmistha");
        s.setMarks(99);

        
        s.setAddress(addr);
        s.setDepartment(dept);

        List<Course> courses = new ArrayList<>();
        courses.add(c1);
        courses.add(c2);

        s.setCourses(courses);

        // ===== Save =====
        session.save(dept);
        session.save(addr);
        session.save(c1);
        session.save(c2);
        session.save(s);

        session.getTransaction().commit();
        session.close();

        System.out.println("Data inserted successfully ✅");
    }
}