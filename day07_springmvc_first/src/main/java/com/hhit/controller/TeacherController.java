package com.hhit.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class TeacherController {

    //    @GetMapping(value = "getTest")
//    public String getTest(){
//        return "get";
//    }
//    @GetMapping(value = "postTest")
//    public String postTest(){
//        return "get";
//    }
    @PostMapping(value = "getTest")
    public String getTest() {
        return "get";
    }

    @PostMapping(value = "postTest")
    public String postTest() {
        return "get";
    }


    @RequestMapping("delete/{id}")
    public String delete(@PathVariable int id){
        System.out.println(id);
        return "get";
    }

    @GetMapping("select/{start}/{end}")
    public String selectByPage(@PathVariable int start,@PathVariable int end){
        System.out.println(start+"\t"+end);
        return "get";
    }
}
