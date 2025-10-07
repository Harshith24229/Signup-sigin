package com.Student.student.service;




import com.Student.student.dtos.LoginRequest;
import com.Student.student.dtos.SignupRequest;
import com.Student.student.entity.User;
import com.Student.student.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public String register(SignupRequest request) {
        if (!request
                .getPassword().equals(request.getConfirmPassword())) {
            return "Passwords do not match!";
        }
        if (userRepository.findByUsername(request.getUsername()).isPresent()) {
            return "Username already exists!";
        }

        User user = new User();
        user.setFullName(request.getFullName());
        user.setEmail(request.getEmail());
        user.setPhone(request.getPhone());
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        userRepository.save(user);
        return "User registered successfully!";
    }

    public String login(LoginRequest request) {
        Optional<User> user = userRepository.findByUsername(request.getUsername());
        if (user.isPresent() &&
                passwordEncoder.matches(request.getPassword(), user.get().getPassword())) {
            return "Login successful!";
        }
        return "Invalid credentials!";
    }
}
