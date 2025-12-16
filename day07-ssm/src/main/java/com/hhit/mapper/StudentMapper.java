package com.hhit.mapper;

import com.hhit.entity.Student;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentMapper {
    @Insert("insert into student values (default,#{name},#{age},#{gender})")
    void save(Student student);

    @Delete("delete from student where id = #{id}")
    void deleteById(int id);

    @Select("select * from student")
    List<Student> selectList();
}
