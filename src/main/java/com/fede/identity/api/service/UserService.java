package com.fede.identity.api.service;

import com.fede.identity.api.domain.User;
import com.fede.identity.api.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service()
public class UserService {

    //Utilizamos esto para persistir en memoria. No hay bd
    private final List<User> users = new ArrayList<>();

    public User create(String name, String email){
        User newUser = User.create(name, email);
        this.users.add(newUser);
        return newUser;
    }

    public List<User> getAll(){
        //sin retornar directamente this.user, creamos una copia
        return new ArrayList<>(this.users);
    }

    public User getById(UUID id){
        return this.users.stream()
                .filter(users -> users.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }

    public User update(UUID id, String name, String email){
        User user = this.getById(id);
        user.update(name, email);
        return user;
    }

    public void delete(UUID id){
        User user = getById(id);
        this.users.remove(user);
    }


}
