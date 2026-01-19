package com.example.day2;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller  //to display html file
//@ResponseBody  //to display only text
public class Home {
    @GetMapping("/")
    public String hello(){
        return "index"; //this is for page
    }
    @GetMapping("/about")
    public String hello1(){
        return "about"; //this is for page
    }
    @GetMapping("/contact")
    public String hello2(){
        return "contact"; //this is for page
    }
    @GetMapping("/home")
    public String hello3(){
        return "home"; //this is for page
    }

}
