package com.book.library.service.interfaces;

import com.book.library.dto.LoginRequest;
import com.book.library.dto.RegisterRequest;

public interface AuthService {
    String register(RegisterRequest registerRequest);
    String login(LoginRequest loginRequest);
}
