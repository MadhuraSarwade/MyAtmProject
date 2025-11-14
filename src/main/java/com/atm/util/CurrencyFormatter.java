package com.atm.util;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;

public class CurrencyFormatter {
    
    private static final Locale INDIAN_LOCALE = new Locale("en", "IN");
    
    public static String formatIndianRupees(BigDecimal amount) {
        if (amount == null) {
            return "₹0.00";
        }
        
        NumberFormat formatter = NumberFormat.getCurrencyInstance(INDIAN_LOCALE);
        return formatter.format(amount);
    }
    
    public static String formatIndianRupees(Double amount) {
        if (amount == null) {
            return "₹0.00";
        }
        
        NumberFormat formatter = NumberFormat.getCurrencyInstance(INDIAN_LOCALE);
        return formatter.format(amount);
    }
    
    public static String formatIndianRupeesWithoutSymbol(BigDecimal amount) {
        if (amount == null) {
            return "0.00";
        }
        
        NumberFormat formatter = NumberFormat.getNumberInstance(INDIAN_LOCALE);
        formatter.setMinimumFractionDigits(2);
        formatter.setMaximumFractionDigits(2);
        return formatter.format(amount);
    }
}