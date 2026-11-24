package fr.com.coach.user.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController 
public class UserRestController {

    @GetMapping("/test")
    public String helloWord(){
        return "Hello Word";
    }

    @PostMapping("/")
    public String postMethodUser(@RequestBody String entity) {
        //TODO: process POST request
        
        return entity;
    }

    @PutMapping("/")
    public String putMethodUser(@RequestBody String entity) {
        //TODO: process POST request
        
        return entity;
    }

    @GetMapping("/")
    public String getMethodUser(@RequestParam String param) {
        return new String();
    }

    @DeleteMapping("/")
    public String deleteMethodUser(){
        
    }
    
    
}
