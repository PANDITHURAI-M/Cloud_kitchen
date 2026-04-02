package com.coherent.kyntra_auth_service.exception;

import com.coherent.kyntra_auth_service.constants.CommonConstants;
import com.coherent.kyntra_auth_service.enums.AuthResponseType;
import com.coherent.kyntra_auth_service.response.CommonResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.nio.file.AccessDeniedException;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {


    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<CommonResponse> userNotFoundException(UserNotFoundException ex){

           CommonResponse response = new CommonResponse();
           response.setStatus(HttpStatus.NOT_FOUND.value());
           response.setMessage(ex.getMessage());

        return ResponseEntity.status(response.getStatus()).body(response);
    }


    @ExceptionHandler(RefreshTokenExpiredException.class)
    public ResponseEntity<AuthResponseType> refreshTokenExpiredException(RefreshTokenExpiredException ex){

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(AuthResponseType.TOKEN_REFRESH_INVALID);
    }


    @ExceptionHandler(TenantSubscriptionFailureException.class)
    public ResponseEntity<AuthResponseType> handleTenantSubscriptionFailure(TenantSubscriptionFailureException ex){
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(AuthResponseType.BLOCKED);
    }

    @ExceptionHandler(LoginFailureException.class)
    public ResponseEntity<AuthResponseType> handleLoginFailureException(LoginFailureException loginFailureException){
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(AuthResponseType.FAILURE);
    }

    @ExceptionHandler(CustomException.class)
    public ResponseEntity<Object> handleCustomValidationException(CustomException ex) {

        Map<String, Object> response = new HashMap<>();
        response.put("statusCode", HttpStatus.INTERNAL_SERVER_ERROR.value());
        response.put("statusMessage", ex.getMessage());

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<Object> handleAccessDeniedException(AccessDeniedException ex){
        return ResponseEntity.status(HttpStatus.FORBIDDEN.value()).body(HttpStatus.FORBIDDEN.value());
    }

    @ExceptionHandler(NullCheckException.class)
    public ResponseEntity<CommonResponse> handleNullCheckException(NullCheckException ex){
        CommonResponse response = new CommonResponse();
        response.setStatus(HttpStatus.BAD_REQUEST.value());
        response.setMessage(ex.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<CommonResponse> handleNotFoundException(NotFoundException ex){
        CommonResponse response = new CommonResponse();
        response.setStatus(HttpStatus.BAD_REQUEST.value());
        response.setMessage(ex.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }


    @ExceptionHandler(Exception.class)
    public ResponseEntity<CommonResponse> handleAllException(Exception ex){
        CommonResponse response = new CommonResponse();
        response.setStatus(HttpStatus.INTERNAL_SERVER_ERROR.value());
        response.setMessage(ex.getMessage());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);

    }

    @ExceptionHandler(InvalidOtpException.class)
    public ResponseEntity<CommonResponse> handleInvalidOtpException(InvalidOtpException ex){
        CommonResponse response=new CommonResponse();
        response.setStatus(CommonConstants.STATUS_SUCCESS_CODE1);
        response.setMessage(ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }

}
