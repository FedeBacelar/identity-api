package com.fede.identity.api.service;

import com.fede.identity.api.domain.User;
import com.fede.identity.api.exception.ResourceNotFoundException;
import com.fede.identity.api.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service()
public class UserService {

    //Utilizamos esto para persistir en memoria. No hay bd
    private final UserRepository userRepository;

    private UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    public User create(String name, String email){
        User newUser = User.create(name, email);
        return this.userRepository.save(newUser);
    }

    public List<User> getAll(){
        return this.userRepository.findAll();
    }

    public User getById(UUID id){
        return this.userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + id));
    }

    public User update(UUID id, String name, String email){
        User user = this.getById(id);
        user.update(name, email);
        return this.userRepository.save(user);
    }

    public void delete(UUID id){
        getById(id);// validamos la existencia
        this.userRepository.deleteById(id);
    }


}
