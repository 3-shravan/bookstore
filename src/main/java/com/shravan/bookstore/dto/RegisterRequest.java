package com.shravan.bookstore.dto;

import com.shravan.bookstore.entity.Role;

import lombok.Data;

@Data
public class RegisterRequest {
  private String name;
  private String email;
  private String password;
  private Role role;
}
