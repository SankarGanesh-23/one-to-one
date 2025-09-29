package com.example.one_to_one.Service;

import com.example.one_to_one.Model.User;
import com.example.one_to_one.Repositery.UserRepositery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.awt.*;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepositery userrepo;


    public List<User> getUser() {
        return userrepo.findAll();
    }

    public User addUser(User user) {
        return userrepo.save(user);
    }

    public String delUser(Long id) {
        userrepo.deleteById(id);
        return "delete success";
    }

    public User updateUser(Long id, User user) {
        Optional<User> u = userrepo.findById(id);

        if (u.isPresent()){
            User get = u.get();
            get.setName(user.getName());
            get.setAadhar(user.getAadhar());
            return userrepo.save(get);
        }
        return user;
    }
}
