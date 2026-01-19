package com.example.day2;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class Home {
    @GetMapping("/")
    public String hello(){
        return "index";
    }
    @GetMapping("/home")
    public String hello2(){
        return "home";
    }
    @GetMapping("/about")
    public String hello3(){
        return "about";
    }
    @GetMapping("/contact")
    public String hello4(){
        return "contact";
    }
}
