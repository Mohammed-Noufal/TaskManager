package com.project.Todo.service;

import com.project.Todo.model.User;
import com.project.Todo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

@Service
public class UserService
{
    @Autowired
    private UserRepository userepo;

    public User createUser(User user)
    {
        return userepo.save(user);
    }

    public User getUserById(long id)
    {
        return userepo.findById(id).orElseThrow(()-> new RuntimeException("User not found"));
    }
}
