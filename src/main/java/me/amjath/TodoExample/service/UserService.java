package me.amjath.TodoExample.service;

import me.amjath.TodoExample.models.User;
import me.amjath.TodoExample.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    public User createUser (User user){
        return userRepository.save(user);
    }

    public User getUserById (Long id){
        return userRepository.findById(id).orElseThrow(()->new RuntimeException("User not found"));
    }

    public List<User> getAllUsers (){
        return userRepository.findAll();
    }

    public Page<User> getAllUsersPaginated (int page, int size){
        Pageable pageable = PageRequest.of(page, size);
        return userRepository.findAll(pageable);
    }

    public User updateUser (User user){
        return userRepository.save(user);
    }

    public void deleteUserById (Long id){
        userRepository.deleteById(id);
    }
}
