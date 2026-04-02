package com.coherent.kyntra_auth_service.service;

import com.coherent.kyntra_auth_service.dto.*;
import com.coherent.kyntra_auth_service.response.BaseResponse;
import com.coherent.kyntra_auth_service.response.CommonResponse;
import com.coherent.kyntra_auth_service.response.LoginResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.NonNull;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public interface AuthService {
    LoginResponse login(LoginDto loginDto, HttpServletRequest request, HttpServletResponse response);

    BaseResponse<String> clientSignUp(ClientSignUpDto clientSignUpDto);

    ResponseEntity<@NonNull CommonResponse> changePassword(ChangePasswordDto changePasswordDto);

    ResponseEntity<@NonNull CommonResponse> otpSend(LoginDto loginDto);

    ResponseEntity<@NonNull CommonResponse> otpVerify(OtpVerifiedDto otpVerifiedDto);

    ResponseEntity<@NonNull CommonResponse> passwordUpdate(UpdatePasswordDto updatePasswordDto);
}
