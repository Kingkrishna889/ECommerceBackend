package com.krishEcom.service;

import com.krishEcom.exception.SellerException;
import com.krishEcom.exception.UserException;
import com.krishEcom.request.LoginRequest;
import com.krishEcom.request.SignupRequest;
import com.krishEcom.response.AuthResponse;
import jakarta.mail.MessagingException;

public interface AuthService {

    void sentLoginOtp(String email) throws UserException, MessagingException;
    String createUser(SignupRequest req) throws SellerException;
    AuthResponse signin(LoginRequest req) throws SellerException;

}
