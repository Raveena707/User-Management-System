package com.raveena.usermanagement.service;

import com.raveena.usermanagement.entity.User;
import com.raveena.usermanagement.exception.UserNotFoundException;
import com.raveena.usermanagement.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public User create(User user) {
        return repository.save(user);
    }

    public List<User> findAll() {
        return repository.findAll();
    }

    public User findById(Long id) {
        return repository.findById(id).orElseThrow(() -> new UserNotFoundException(id));
    }

    public User update(Long id, User changes) {
        User user = findById(id);
        user.setName(changes.getName());
        user.setEmail(changes.getEmail());
        return repository.save(user);
    }

    public void delete(Long id) {
        repository.delete(findById(id));
    }
}
