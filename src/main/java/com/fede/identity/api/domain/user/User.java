package com.fede.identity.api.domain.user;

import java.time.LocalDateTime;
import java.util.UUID;

public class User {

    private final UUID id;
    private String name;
    private String email;
    private boolean active;
    private final LocalDateTime createdAt;

    // Constructor privado para forzar uso de factory
    private User(UUID id, String name, String email, boolean active, LocalDateTime createdAt){
        this.id = id;
        this.name = name;
        this.email = email;
        this.active = active;
        this.createdAt = createdAt;
    }

    // Factory method
    public static User create(String name, String email){
        // 1- Validaciones
        validateName(name);
        validateEmail(email);

        // 2- Construccion
        return new User(
                UUID.randomUUID(),
                name,
                email,
                true,
                LocalDateTime.now()
        );
    }

    // --------------------------
    // Comportamiento del dominio
    // --------------------------

    public void update(String name, String email){
        // 1- Validaciones
        validateName(name);
        validateEmail(email);

        this.name = name;
        this.email = email;
    }

    public void deactivate(){
        this.active = false;
    }





    // ---------------------
    // Validaciones internas
    // ---------------------

    public static void validateName(String name){
        if(name == null || name.isBlank()){
            throw new IllegalArgumentException("Name cannot be empty");
        }
    }

    public static void validateEmail(String email){
        if(email == null || email.isBlank()){
            throw new IllegalArgumentException("Email cannot be empty");
        }
    }


    // -----------------------------------------------------------------
    // Getters
    // todo (con lombok podriamos evitar el boilerplate con decoradores)
    // -----------------------------------------------------------------

    public UUID getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public String getEmail() {
        return this.email;
    }

    public boolean isActive() {
        return this.active;
    }

    public LocalDateTime getCreatedAt() {
        return this.createdAt;
    }


}
