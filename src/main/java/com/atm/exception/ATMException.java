package com.atm.exception;

public class ATMException extends RuntimeException {
    private final String errorCode;
    
    public ATMException(String message) {
        super(message);
        this.errorCode = "ATM_001";
    }
    
    public ATMException(String message, String errorCode) {
        super(message);
        this.errorCode = errorCode;
    }
    
    public ATMException(String message, Throwable cause, String errorCode) {
        super(message, cause);
        this.errorCode = errorCode;
    }
    
    public String getErrorCode() {
        return errorCode;
    }
}

// Specific exception types
class InsufficientBalanceException extends ATMException {
    public InsufficientBalanceException(String message) {
        super(message, "ATM_002");
    }
}

class DailyLimitExceededException extends ATMException {
    public DailyLimitExceededException(String message) {
        super(message, "ATM_003");
    }
}

class InvalidOTPException extends ATMException {
    public InvalidOTPException(String message) {
        super(message, "ATM_004");
    }
}

class ATMOutOfServiceException extends ATMException {
    public ATMOutOfServiceException(String message) {
        super(message, "ATM_005");
    }
}