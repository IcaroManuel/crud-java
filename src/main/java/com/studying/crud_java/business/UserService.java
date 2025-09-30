package com.studying.crud_java.business;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.studying.crud_java.infrastruture.entitys.User;
import com.studying.crud_java.infrastruture.repositories.UserRepository;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public void createUser(User user) {
        userRepository.saveAndFlush(user);
    }

    public void readUserById(Integer id) {
        userRepository.findById(id);
    }

    public User readUserByEmail(String email) {
        return userRepository.findByEmail(email).orElseThrow(
                () -> new RuntimeException("Email not found"));
    }

    public void updateUser(Integer id, User user) {

        User userData = userRepository.findById(id).orElseThrow(
                () -> new RuntimeException("User not found"));

        User userUpdated = User.builder()
                // .email(user.getEmail() != null ? user.getEmail() : userData.getEmail())
                // .name(user.getName() != null ? user.getName() : userData.getName())

                .email(Optional.ofNullable(user.getEmail()).orElse(userData.getEmail()))
                .name(Optional.ofNullable(user.getName()).orElse(userData.getName()))

                .id(userData.getId())
                .build();

        userRepository.saveAndFlush(userUpdated);

    }

    public void deleteUser(Integer id) {
        userRepository.deleteById(id);
    }

    public void deleteUserByEmail(String email) {
        userRepository.deleteByEmail(email);
    }
}
