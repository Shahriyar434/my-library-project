package com.book.library.service.interfaces;

import com.book.library.dto.LoginRequest;
import com.book.library.dto.RegisterRequest;

public interface UserService {
    RegisterRequest register(RegisterRequest request);
    LoginRequest login(LoginRequest request);
}
