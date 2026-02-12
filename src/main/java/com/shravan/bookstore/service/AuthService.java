package com.shravan.bookstore.service;

import com.shravan.bookstore.dto.RegisterRequest;
import com.shravan.bookstore.dto.RegisterResponse;

public interface AuthService {

  RegisterResponse register(RegisterRequest request);

}
