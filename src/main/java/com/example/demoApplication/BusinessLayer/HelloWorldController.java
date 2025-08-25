package com.example.demoApplication.BusinessLayer;

import com.example.demoApplication.ModelLayer.User;
import com.example.demoApplication.SpringDataJPA.Books;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class HelloWorldController {
    @Autowired
    private Books books;
    @Autowired
    private BookserviceImpl bookserviceimpl;
    @GetMapping("/get")
    public String name() {
        return "hello welcome Book ceter";
    }
    @GetMapping("/findby{id}")
    public User FindbyId(@PathVariable int id){
        return books.findByid(id);
    }
    @GetMapping("/findAll")
    public List<User> findAll(){
        return books.findUsers();
    }
    @DeleteMapping("/delete")
    public String deleteBooks(){
        books.deleteBooks();
        return "balance Books Available";
    }
}
