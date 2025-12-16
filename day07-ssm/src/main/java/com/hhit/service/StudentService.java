package com.hhit.service;

import com.hhit.entity.Student;

import java.util.List;

public interface StudentService {
    void save(Student student);

    void deleteById(int id);

    List<Student> selectList();
}
