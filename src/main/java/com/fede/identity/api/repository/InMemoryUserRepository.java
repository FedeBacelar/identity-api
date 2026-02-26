package com.fede.identity.api.repository;

import com.fede.identity.api.domain.User;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class InMemoryUserRepository implements UserRepository {

    private final Map<UUID, User> storage = new HashMap<>();

    @Override
    public User save(User user) {
        this.storage.put(user.getId(), user);
        return user;
    }

    @Override
    public Optional<User> findById(UUID id) {
        return Optional.ofNullable(this.storage.get(id));
    }

    @Override
    public List<User> findAll() {
        return new ArrayList<>(this.storage.values());
    }

    @Override
    public void deleteById(UUID id) {
        this.storage.remove(id);
    }
}
