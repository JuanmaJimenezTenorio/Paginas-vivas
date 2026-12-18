package com.juanmajt.paginas_vivas.service;

import com.juanmajt.paginas_vivas.domain.User;
import com.juanmajt.paginas_vivas.exception.UserExistsAlreadyException;
import com.juanmajt.paginas_vivas.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public User addUser(User user) throws UserExistsAlreadyException {
        User existingUser = userRepository.findByEmail(user.getEmail());
        if (existingUser != null) {
            throw new UserExistsAlreadyException();
        }
        return userRepository.save(user);
    }
}
