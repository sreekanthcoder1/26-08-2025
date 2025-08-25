package com.example.demoApplication.SpringDataJPA;

import com.example.demoApplication.ModelLayer.User;

import java.util.List;

public interface Books  {
    List<User>findUsers();
    User findByid(int id);
    void deleteBooks();



}
