package com.hhit.controller;

import com.hhit.entity.Teacher;
import com.hhit.service.TeacherService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.List;

@Controller
public class TeacherController {
    @Resource
    private TeacherService service;

    @GetMapping(value = "selectList")
    public String selectList(HttpServletRequest request) {
        List<Teacher> list = service.selectList();
        request.setAttribute("list", list);
        return "list";
    }

    @RequestMapping("delete/{id}")
    public String deleteById(@PathVariable Integer id) {
        service.deleteById(id);
        return "redirect:/selectList";
    }

    @PostMapping("save")
    public String save(Teacher teacher) {
        service.save(teacher);
        return "redirect:/selectList";
    }

    @GetMapping("preUpdate/{id}")
    public String preUpdate(@PathVariable Integer id, HttpServletRequest request) {
        Teacher teacher = service.selectById(id);
        request.setAttribute("teacher", teacher);
        return "updateData";
    }

    @RequestMapping(value = "update",method =RequestMethod.GET)
    public String update(Teacher teacher) {
        service.update(teacher);
        return "redirect:/selectList";
    }
}
