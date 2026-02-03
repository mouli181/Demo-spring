package com.example.demothird.service;

import com.example.demothird.model.Student;
import com.example.demothird.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentRepository sr;

    public List<Student> getusers() {
        return sr.findAll();
    }

    public Student addstu(Student stu) {
        return sr.save(stu);
    }


    public String delstu(Long stuId) {
        sr.deleteById(stuId);
        return "delete success";
    }

    public Optional<Student> getid(Long stuId) {
        return sr.findById(stuId);
    }


    public Student updateStu(Long stuId, Student s) {
        Optional<Student> stu = sr.findById(stuId);

        if(stu.isPresent()){
            Student student = stu.get();
            student.setName(s.getName());
            student.setAge(s.getAge());

            return sr.save(student);
        }
        else{
            return null;
        }
    }
}

