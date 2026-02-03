package com.example.demothird.controller;

import com.example.demothird.model.Student;
import com.example.demothird.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class StudentController {

    @Autowired
    private StudentService ss;

    @GetMapping("/get")
    public List<Student> getusers(){
        return ss.getusers();
    }

    @PostMapping("/add")
    public Student addstu(@RequestBody Student stu){
        return ss.addstu(stu);
    }

    @DeleteMapping("/del/{stu_id}")
    public String delstu(@PathVariable Long stu_id) {
        return ss.delstu(stu_id);
    }

    @GetMapping("/getid/{stu_id}")
    public Optional<Student> getid(@PathVariable Long stu_id){
        return ss.getid(stu_id);
    }

    @PutMapping("/update/{stu_id}")
    public Student updateStu(@PathVariable Long stu_id,@RequestBody Student s){
        return ss.updateStu(stu_id,s);
    }

}
