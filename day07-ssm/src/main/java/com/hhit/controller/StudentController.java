package com.hhit.controller;

import com.hhit.entity.Student;
import com.hhit.service.StudentServiceImpl;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.List;

@Controller
public class StudentController {
    @Resource
    private StudentServiceImpl service;

    @GetMapping("selectList")
    public String selectList(HttpServletRequest request){
        List<Student> students = service.selectList();
        request.setAttribute("list",students);
        return "list";
    }

    @RequestMapping(value = "save",method ={ RequestMethod.GET,RequestMethod.POST})
    public String save(Student student){
        service.save(student);
        return "redirect:/selectList";
    }

    @RequestMapping("delete/{id}")
    public String delete(@PathVariable int id){
        service.deleteById(id);
        return "redirect:/selectList";
    }
}
