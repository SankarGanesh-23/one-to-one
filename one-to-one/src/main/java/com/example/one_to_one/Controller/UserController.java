package com.example.one_to_one.Controller;

import com.example.one_to_one.Model.User;
import com.example.one_to_one.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userser;

    @GetMapping("/get")
    public List<User> getUser() {
        return userser.getUser();
    }

    @PostMapping("/add")
    public User addUser(@RequestBody User user){
        return userser.addUser(user);
    }

    @DeleteMapping("/{id}")
    public String delUser(@PathVariable Long id) {
        return userser.delUser(id);
    }

    @PutMapping("/{id}")
    public User updateUser(@PathVariable Long id,@RequestBody User user) {
        return userser.updateUser(id,user);
    }

}
