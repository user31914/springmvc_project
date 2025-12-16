package com.hhit.controller;

import com.hhit.entity.Student;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

//@Controller
//用下面这个注解表示所有方法都是以json格式进行返回
@RestController
public class returnController {

    @RequestMapping("returnJson")
    //@ResponseBody
    public Object returnJson(){
        Student student = new Student();
        student.setId(1).setName("李四").setAge(20).setGender("男");
        return student;
    }
}
