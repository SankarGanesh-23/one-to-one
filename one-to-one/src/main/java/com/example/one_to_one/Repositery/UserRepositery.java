package com.example.one_to_one.Repositery;

import com.example.one_to_one.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepositery extends JpaRepository<User,Long> {
}
