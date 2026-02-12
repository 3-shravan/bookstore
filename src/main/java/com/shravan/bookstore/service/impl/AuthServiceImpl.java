package com.shravan.bookstore.service.impl;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.shravan.bookstore.dto.RegisterRequest;
import com.shravan.bookstore.dto.RegisterResponse;
import com.shravan.bookstore.entity.User;
import com.shravan.bookstore.repository.UserRepository;
import com.shravan.bookstore.service.AuthService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

  private final UserRepository userRepository;
  private final PasswordEncoder passwordEncoder;

  @Override
  public RegisterResponse register(RegisterRequest request) {
    if (userRepository.existsByEmail(request.getEmail())) {
      throw new RuntimeException("Email already exists");
    }

    User user = User.builder()
        .name(request.getName())
        .email(request.getEmail())
        .password(passwordEncoder.encode(request.getPassword()))
        .role(request.getRole())
        .build();

    User savedUser = userRepository.save(user);

    return RegisterResponse.builder()
        .id(savedUser.getId())
        .name(savedUser.getName())
        .email(savedUser.getEmail())
        .role(savedUser.getRole().name())
        .build();
  }

}
