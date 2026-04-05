package com.krishEcom.service;

import com.krishEcom.model.VerificationCode;

public interface VerificationService {

    VerificationCode createVerificationCode(String otp, String email);
}
