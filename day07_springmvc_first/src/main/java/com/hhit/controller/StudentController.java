package com.hhit.controller;

import com.hhit.entity.User;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import java.util.ArrayList;
import java.util.List;

@RequestMapping("stu")
@Controller
public class StudentController {

    @RequestMapping("select")
    public ModelAndView selectList() {
        List<String> list = new ArrayList<>();
        list.add("AAA");
        list.add("BBB");
        list.add("CCC");
        list.add("DDD");
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("view.jsp");
        modelAndView.addObject("list", list);
        return modelAndView;
    }

    @RequestMapping("view")
    public String view(HttpServletRequest request) {
        List<String> list = new ArrayList<>();
        list.add("HHH");
        list.add("CCC");
        list.add("SSS");
        list.add("NNN");
        request.setAttribute("list", list);
        return "view";
    }

    @RequestMapping("login")
    public String login() {
        return "login";
    }

    @RequestMapping("loginSubmit")
    public String loginSubmit(User user) {
        if ("huanghua".equals(user.getName()) && "123hh".equals(user.getPwd())) {
            return "success";
        }
        return "fail";
    }
}
