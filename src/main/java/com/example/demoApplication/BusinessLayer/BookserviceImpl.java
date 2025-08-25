package com.example.demoApplication.BusinessLayer;

import com.example.demoApplication.ModelLayer.User;
import com.example.demoApplication.SpringDataJPA.Books;

import java.util.ArrayList;
import java.util.List;

public class BookserviceImpl implements Books {

    List<User> listadd = new ArrayList<>();

    BookserviceImpl() {
        listadd.add(new User(1, "The Great Gatsby", "F. Scott Fitzgerald"));
        listadd.add(new User(2, "1984", "George Orwell"));
        listadd.add(new User(3, "To Kill a Mockingbird", "Harper Lee"));
    }

    @Override
    public List<User> findUsers() {
        return listadd;
    }

    @Override
    public User findByid(int id) {
        return listadd.stream().filter(listadd -> listadd.getId() == id).findFirst().orElse(null);
    }

    @Override
    public void deleteBooks() {
        listadd.clear();

    }
}