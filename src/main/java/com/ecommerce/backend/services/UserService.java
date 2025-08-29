package com.ecommerce.backend.services;

import com.ecommerce.backend.dtos.UserRegisterDTO;
import com.ecommerce.backend.dtos.UserResponseDTO;
import com.ecommerce.backend.dtos.UserUpdaterDTO;
import com.ecommerce.backend.entities.User;
import com.ecommerce.backend.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserResponseDTO register(UserRegisterDTO dto){
        if(userRepository.existsByEmail(dto.getEmail())){
            throw new RuntimeException("Email already used");
        }
        if (userRepository.existsByUsername(dto.getUsername())){
            throw new RuntimeException("Username already used");
        }
        if (userRepository.existsByPhoneNumber(dto.getPhoneNumber())){
            throw new RuntimeException("Phone number already used");
        }
        validatePassword(dto.getPassword());
        User user = User.builder()
                .email(dto.getEmail())
                .password(passwordEncoder.encode(dto.getPassword()))
                .firstName(dto.getFirstName())
                .lastName(dto.getLastName())
                .phoneNumber(dto.getPhoneNumber())
                .profileImage(dto.getProfileImage())
                .username(dto.getUsername())
                .build();

        User saved = userRepository.save(user);

        return new UserResponseDTO(
                saved.getId(),
                saved.getUsername(),
                saved.getEmail(),
                saved.getFirstName(),
                saved.getLastName(),
                saved.getPhoneNumber());
    }

    public void deleteUser(Long id){
        if (userRepository.existsById(id)){
            userRepository.deleteById(id);
        }else {
            throw new RuntimeException("User not found");
        }
    }

    public UserResponseDTO getUserById(Long id){
        User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));

        return new UserResponseDTO(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getFirstName(),
                user.getLastName(),
                user.getPhoneNumber()
        );
    }

    public UserResponseDTO updateUser(Long id, UserUpdaterDTO updatedUser){
        if (userRepository.existsByPhoneNumber(updatedUser.getPhoneNumber())){
            throw new RuntimeException("Phone number already used");
        }
        if (userRepository.existsByUsername(updatedUser.getUsername())){
            throw new RuntimeException("Username already used");
        }
        return userRepository.findById(id).map(user -> {
            user.setFirstName(updatedUser.getFirstName());
            user.setLastName(updatedUser.getLastName());
            user.setUsername(updatedUser.getUsername());
            user.setProfileImage(updatedUser.getProfileImage());
            user.setPhoneNumber(updatedUser.getPhoneNumber());

            User updated = userRepository.save(user);

            return new UserResponseDTO(
                    updated.getId(),
                    updated.getUsername(),
                    updated.getEmail(),
                    updated.getFirstName(),
                    updated.getLastName(),
                    updated.getPhoneNumber());
        }).orElseThrow(() -> new RuntimeException("User not found"));
    }

    public List<UserResponseDTO> getAllUsers(){
        List<UserResponseDTO> users = new ArrayList<>();
        for(User user : userRepository.findAll()){
            users.add(new UserResponseDTO(
                            user.getId(),
                            user.getUsername(),
                            user.getEmail(),
                            user.getFirstName(),
                            user.getLastName(),
                            user.getPhoneNumber()
            ));
        }
        return users;
    }

    private void validatePassword(String password){
        if (password == null || password.isBlank()) {
            throw new RuntimeException("Password cannot be empty");
        }
        if (password.length() < 8) {
            throw new RuntimeException("Password must be at least 8 characters long");
        }
        if (!password.matches(".*[A-Z].*")) {
            throw new RuntimeException("Password must contain at least one uppercase letter");
        }
        if (!password.matches(".*[a-z].*")) {
            throw new RuntimeException("Password must contain at least one lowercase letter");
        }
        if (!password.matches(".*\\d.*")) {
            throw new RuntimeException("Password must contain at least one digit");
        }
        if (!password.matches(".*[@$!%*?&].*")) {
            throw new RuntimeException("Password must contain at least one special character (@$!%*?&)");
        }
    }
}
