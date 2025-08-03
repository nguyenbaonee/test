package com.example.Prj.exception;

public enum ErrorCode {

    USER_EXISTS(1001, "User_existsed"),
    USER_NOTFOUND(1002,"User_not_found"),
    ERROR_CODE(1003,"ERROR");

    private final int code;
    private final String message;

    ErrorCode (int code, String message) {
        this.code = code;
        this.message = message;
    }

    public int getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
}
