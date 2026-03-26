package com.expensetracker.service;

import com.expensetracker.dto.AuthRequest;
import com.expensetracker.dto.RegisterRequest;

public interface AuthService {
    String login(AuthRequest authRequest);
    String register(RegisterRequest registerRequest);
}
