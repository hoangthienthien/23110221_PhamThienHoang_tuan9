package com.example.demo.graph.mutation;

import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import org.springframework.stereotype.Component;

@Component
public class UserMutation {

    private final UserRepository userRepository;

    public UserMutation(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User createUser(String fullname, String email, String password, String phone) {
        User user = User.builder()
                .fullname(fullname)
                .email(email)
                .password(password)
                .phone(phone)
                .build();
        return userRepository.save(user);
    }

    public User updateUser(Long id, String fullname, String email, String phone) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));

        if (fullname != null) user.setFullname(fullname);
        if (email != null) user.setEmail(email);
        if (phone != null) user.setPhone(phone);
        return userRepository.save(user);
    }

    public boolean deleteUser(Long id) {
        userRepository.deleteById(id);
        return true;
    }
}
