package com.example.Prj.exception;

import com.example.Prj.dto.request.ApiResponse;
import com.example.Prj.dto.response.StudentResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler (value = Exception.class)
    public ResponseEntity<ApiResponse> handleException (RuntimeException e) {
        ApiResponse apiResponse = new ApiResponse();
        apiResponse.setCode(ErrorCode.ERROR_CODE.getCode());
        apiResponse.setMessage(ErrorCode.ERROR_CODE.getMessage());
        return ResponseEntity.badRequest().body(apiResponse);
    }


    @ExceptionHandler (value = AppException.class)
    public ResponseEntity<ApiResponse> handleAppException(AppException e) {
        ErrorCode errorCode = e.getErrorCode();
        ApiResponse apiResponse = new ApiResponse();
        apiResponse.setCode(errorCode.getCode());
        apiResponse.setMessage(errorCode.getMessage());
        return ResponseEntity.badRequest().body(apiResponse);
    }


}
