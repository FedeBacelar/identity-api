package com.fede.identity.api.interfaces.rest;

import com.fede.identity.api.domain.user.User;
import com.fede.identity.api.dto.CreateUserRequest;
import com.fede.identity.api.dto.UpdateUserRequest;
import com.fede.identity.api.dto.UserResponse;
import com.fede.identity.api.mapper.UserMapper;
import com.fede.identity.api.application.usecase.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }

    @PostMapping("create")
    public ResponseEntity<UserResponse> create(@Valid @RequestBody CreateUserRequest request){
        User user = userService.create(request.getName(), request.getEmail());
        UserResponse response = UserMapper.toResponse(user);

        //Estamos especificando: 1-Created 201 2-Location (ej: /user/asdasd-dasad-1asd
        return ResponseEntity
                .created(URI.create("/users/" + user.getId()))
                .body(response);
    }

    @GetMapping("getAll")
    public ResponseEntity<List<UserResponse>> getAll(){
        List<UserResponse> response =
                userService.getAll()
                .stream()
                .map(UserMapper::toResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserResponse> update(@PathVariable UUID id, @Valid @RequestBody UpdateUserRequest request){
        User user = userService.update(id, request.getName(), request.getEmail());

        return ResponseEntity.ok(UserMapper.toResponse(user));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id){
        userService.delete(id);
        return ResponseEntity.noContent().build();
    }



}
