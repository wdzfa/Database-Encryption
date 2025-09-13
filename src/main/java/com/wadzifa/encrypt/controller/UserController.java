package com.wadzifa.encrypt.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.wadzifa.encrypt.entity.UserDetail;
import com.wadzifa.encrypt.repository.DetailRepository;

@RestController
@RequestMapping("api/users")
public class UserController {
    
    @Autowired
    private DetailRepository repository;

    @PostMapping
    public UserDetail createOne(@RequestBody UserDetail request){
        return repository.save(request);
    }

    @GetMapping
    public Iterable<UserDetail> findAll(){
        return repository.findAll();
    }
}
