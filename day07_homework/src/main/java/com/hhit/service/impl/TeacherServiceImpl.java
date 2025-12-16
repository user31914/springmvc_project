package com.hhit.service.impl;

import com.hhit.entity.Teacher;
import com.hhit.mapper.TeacherMapper;
import com.hhit.service.TeacherService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;

@Service
public class TeacherServiceImpl implements TeacherService {
    @Resource
    private TeacherMapper mapper;

    @Override
    public void save(Teacher teacher) {
       mapper.save(teacher);
    }

    @Override
    public void deleteById(Integer id) {
      mapper.deleteById(id);
    }

    @Override
    public void update(Teacher teacher) {
     mapper.update(teacher);
    }

    @Override
    public Teacher selectById(Integer id) {
        return mapper.selectById(id);
    }

    @Override
    public List<Teacher> selectList() {
        return mapper.selectList();
    }
}
