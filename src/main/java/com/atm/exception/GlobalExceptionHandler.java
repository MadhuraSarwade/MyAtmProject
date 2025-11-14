package com.atm.exception;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.servlet.http.HttpServletRequest;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ATMException.class)
    public String handleATMException(ATMException ex, Model model, RedirectAttributes redirectAttributes, HttpServletRequest request) {
        String requestURI = request.getRequestURI();
        
        if (requestURI.contains("/api/")) {
            // API error handling
            model.addAttribute("error", ex.getMessage());
            model.addAttribute("errorCode", ex.getErrorCode());
            return "error";
        } else {
            // Web error handling
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
            
            if (ex instanceof InsufficientBalanceException) {
                return "redirect:/withdraw";
            } else if (ex instanceof DailyLimitExceededException) {
                return "redirect:/withdraw";
            } else if (ex instanceof InvalidOTPException) {
                return "redirect:/cardless";
            } else if (ex instanceof ATMOutOfServiceException) {
                return "redirect:/";
            } else {
                return "redirect:/dashboard";
            }
        }
    }

    @ExceptionHandler(Exception.class)
    public String handleGenericException(Exception ex, Model model, RedirectAttributes redirectAttributes) {
        // Log the exception
        ex.printStackTrace();
        
        redirectAttributes.addFlashAttribute("error", 
            "System temporarily unavailable. Please try again later.");
        return "redirect:/dashboard";
    }

    @ExceptionHandler(org.springframework.dao.DataAccessException.class)
    public String handleDataAccessException(org.springframework.dao.DataAccessException ex, RedirectAttributes redirectAttributes) {
        redirectAttributes.addFlashAttribute("error", 
            "Database connection issue. Please try again.");
        return "redirect:/";
    }
}