package com.hhit.service;

import com.hhit.entity.Teacher;

import java.util.List;


public interface TeacherService {
    void save(Teacher teacher);

    void deleteById(Integer id);

    void update(Teacher teacher);

    Teacher selectById(Integer id);

    List<Teacher> selectList();
}
