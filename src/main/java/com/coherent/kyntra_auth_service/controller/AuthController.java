package com.coherent.kyntra_auth_service.controller;


import com.coherent.kyntra_auth_service.dto.*;
import com.coherent.kyntra_auth_service.enums.AuthResponseType;
import com.coherent.kyntra_auth_service.exception.CustomException;
import com.coherent.kyntra_auth_service.model.Users;
import com.coherent.kyntra_auth_service.repository.UsersRepository;
import com.coherent.kyntra_auth_service.response.*;
import com.coherent.kyntra_auth_service.service.AuthService;
import com.coherent.kyntra_auth_service.util.JwtUtil;
import io.jsonwebtoken.Claims;
import io.swagger.v3.oas.annotations.Parameter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.NonNull;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;
    private final JwtUtil jwtUtil;
    private final UsersRepository usersRepository;

    public AuthController(AuthService authService, JwtUtil jwtUtil, UsersRepository usersRepository) {
        this.authService = authService;
        this.jwtUtil = jwtUtil;
        this.usersRepository = usersRepository;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginDto loginDto,
                                               @Parameter(description = "X-Login-Email", required = true)
                                               @RequestHeader("X-Login-Email") String email, HttpServletRequest request,
                                               HttpServletResponse response) {
        LoginResponse loginResponse = authService.login(loginDto,request,response);
        return ResponseEntity.ok(loginResponse);
    }

    @PostMapping("/refresh")
    public ResponseEntity<RefreshTokenResponse> refreshToken(@RequestBody RefreshTokenDto refreshTokenDto) {

       RefreshTokenResponse refreshTokenResponse = new RefreshTokenResponse();

       Claims claims = jwtUtil.parseToken(refreshTokenDto.getRefreshToken());

        boolean expired = jwtUtil.isTokenExpired(claims);

        if (expired) {

            refreshTokenResponse.setStatus(AuthResponseType.TOKEN_REFRESH_INVALID.getStatus());
            refreshTokenResponse.setMessage(AuthResponseType.TOKEN_REFRESH_INVALID.getMessage());
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(refreshTokenResponse);
        }

        Number userId = claims.get("id", Number.class);
        if (userId == null) {

            refreshTokenResponse.setStatus(AuthResponseType.TOKEN_REFRESH_INVALID.getStatus());
            refreshTokenResponse.setMessage(AuthResponseType.TOKEN_REFRESH_INVALID.getMessage());
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(refreshTokenResponse);
        }

        Long id = userId.longValue();

        Users users = usersRepository.findById(id)
                .orElseThrow(() -> new CustomException("User not found"));

        TokenResponse tokenResponse = jwtUtil.generateToken(users);


        refreshTokenResponse.setStatus(AuthResponseType.REFRESH_SUCCESS.getStatus());
        refreshTokenResponse.setMessage(AuthResponseType.REFRESH_SUCCESS.getMessage());
        refreshTokenResponse.setTokenResponse(tokenResponse);

        return ResponseEntity.ok(refreshTokenResponse);
    }

    @PutMapping("/change/password")
    public ResponseEntity<@NonNull CommonResponse> changePassword(@RequestBody ChangePasswordDto changePasswordDto){
        return authService.changePassword(changePasswordDto);
    }

    @PostMapping("/otp/send")
    public ResponseEntity<@NonNull CommonResponse> otpSend(@RequestBody LoginDto loginDto ){
        return authService.otpSend(loginDto);
    }


    @PostMapping("/otp/verify")
    public ResponseEntity<@NonNull CommonResponse> otpVerify(@RequestBody OtpVerifiedDto otpVerifiedDto){
        return authService.otpVerify(otpVerifiedDto);
    }

    @PutMapping("/password/Update")
    public ResponseEntity<@NonNull CommonResponse> passwordUpdate(@RequestBody UpdatePasswordDto updatePasswordDto){
        return authService.passwordUpdate(updatePasswordDto);
    }









}
