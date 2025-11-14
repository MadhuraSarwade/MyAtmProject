package com.atm.controller;

import com.atm.entity.Account;
import com.atm.service.ATMService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.servlet.http.HttpSession;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Controller
public class ATMController {

    @Autowired
    private ATMService atmService;

    // ========== FIXED WITHDRAWAL METHODS ==========

    @GetMapping("/withdraw")
    public String withdrawPage(HttpSession session, Model model) {
        try {
            Account account = (Account) session.getAttribute("account");
            if (account == null) {
                return "redirect:/";
            }
            
            model.addAttribute("account", account);
            model.addAttribute("atmLocation", session.getAttribute("atmLocation"));
            model.addAttribute("quickAmounts", List.of(500, 1000, 2000, 5000, 10000));
            
            return "withdraw";
            
        } catch (Exception e) {
            model.addAttribute("error", "Failed to load withdrawal page");
            return "redirect:/dashboard";
        }
    }

    @PostMapping("/withdraw")
    public String processWithdraw(@RequestParam BigDecimal amount,
                                  HttpSession session,
                                  RedirectAttributes redirectAttributes) {
        try {
            System.out.println("=== PROCESSING WITHDRAWAL ===");
            
            Account account = (Account) session.getAttribute("account");
            Integer atmId = (Integer) session.getAttribute("atmId");
            
            if (account == null || atmId == null) {
                redirectAttributes.addFlashAttribute("error", "Session expired. Please login again.");
                return "redirect:/";
            }

            System.out.println("Calling ATMService.withdraw()...");
            Map<String, Object> result = atmService.withdraw(account.getAccountNumber(), amount, atmId);

            if (Boolean.TRUE.equals(result.get("success"))) {
                // Update session with latest account info
                Optional<Account> updatedAccount = atmService.getAccount(account.getAccountNumber());
                updatedAccount.ifPresent(acc -> session.setAttribute("account", acc));

                redirectAttributes.addFlashAttribute("success", result.get("message"));
                System.out.println("Withdrawal successful!");
            } else {
                String errorMessage = (String) result.get("error");
                redirectAttributes.addFlashAttribute("error", errorMessage);
                System.out.println("Withdrawal failed: " + errorMessage);
            }
        } catch (Exception e) {
            System.out.println("Unexpected error in withdrawal: " + e.getMessage());
            redirectAttributes.addFlashAttribute("error", "Unexpected error. Please try again.");
        }
        return "redirect:/dashboard";
    }

    // ========== KEEP ALL OTHER METHODS AS THEY ARE ==========

    @GetMapping("/")
    public String home(Model model) {
        try {
            List<com.atm.entity.ATM> activeATMs = atmService.getActiveATMs();
            model.addAttribute("activeATMs", activeATMs);
            model.addAttribute("message", "Welcome to Indian Bank ATM System");
            return "login";
        } catch (Exception e) {
            model.addAttribute("error", "System temporarily unavailable. Please try again later.");
            return "login";
        }
    }

    @PostMapping("/login")
    public String login(@RequestParam String accountNumber,
                        @RequestParam String pin,
                        @RequestParam(defaultValue = "1") Integer atmId,
                        HttpSession session,
                        Model model) {
        try {
            Account account = atmService.authenticate(accountNumber, pin);
            session.setAttribute("account", account);
            session.setAttribute("atmId", atmId);
            
            atmService.getActiveATMs().stream()
                .filter(a -> a.getAtmId().equals(atmId))
                .findFirst()
                .ifPresent(atm -> session.setAttribute("atmLocation", atm.getLocation()));

            return "redirect:/dashboard";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("activeATMs", atmService.getActiveATMs());
            return "login";
        }
    }

    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        try {
            Account account = (Account) session.getAttribute("account");
            if (account == null) {
                return "redirect:/";
            }

            Optional<Account> updatedAccount = atmService.getAccount(account.getAccountNumber());
            updatedAccount.ifPresent(acc -> {
                session.setAttribute("account", acc);
                model.addAttribute("account", acc);
            });

            String atmLocation = (String) session.getAttribute("atmLocation");
            model.addAttribute("atmLocation", atmLocation != null ? atmLocation : "Unknown Location");
            model.addAttribute("quickAmounts", List.of(500, 1000, 2000, 5000, 10000));
            
            return "dashboard";
            
        } catch (Exception e) {
            session.invalidate();
            model.addAttribute("error", "Session expired. Please login again.");
            return "redirect:/";
        }
    }

    @GetMapping("/balance")
    public String balance(HttpSession session, Model model) {
        try {
            Account account = (Account) session.getAttribute("account");
            if (account == null) {
                return "redirect:/";
            }
            BigDecimal currentBalance = atmService.checkBalance(account.getAccountNumber());
            model.addAttribute("account", account);
            model.addAttribute("currentBalance", currentBalance);
            model.addAttribute("atmLocation", session.getAttribute("atmLocation"));
            return "balance";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return "redirect:/dashboard";
        }
    }

    @GetMapping("/deposit")
    public String depositPage(HttpSession session, Model model) {
        try {
            Account account = (Account) session.getAttribute("account");
            if (account == null) {
                return "redirect:/";
            }
            model.addAttribute("account", account);
            model.addAttribute("atmLocation", session.getAttribute("atmLocation"));
            return "deposit";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return "redirect:/dashboard";
        }
    }

    @PostMapping("/deposit")
    public String processDeposit(@RequestParam BigDecimal amount,
                                HttpSession session,
                                RedirectAttributes redirectAttributes) {
        try {
            Account account = (Account) session.getAttribute("account");
            Integer atmId = (Integer) session.getAttribute("atmId");
            if (account == null || atmId == null) {
                return "redirect:/";
            }

            Map<String, Object> result = atmService.deposit(account.getAccountNumber(), amount, atmId);
            
            if (Boolean.TRUE.equals(result.get("success"))) {
                Optional<Account> updatedAccount = atmService.getAccount(account.getAccountNumber());
                updatedAccount.ifPresent(acc -> session.setAttribute("account", acc));
                
                redirectAttributes.addFlashAttribute("success", result.get("message"));
            } else {
                redirectAttributes.addFlashAttribute("error", result.get("error"));
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Deposit failed: " + e.getMessage());
        }
        return "redirect:/dashboard";
    }

    @GetMapping("/transaction-history")
    public String transactionHistory(HttpSession session, Model model) {
        try {
            Account account = (Account) session.getAttribute("account");
            if (account == null) {
                return "redirect:/";
            }
            
            List<com.atm.entity.Transaction> transactions = atmService.getTransactionHistory(account.getAccountNumber());
            model.addAttribute("account", account);
            model.addAttribute("transactions", transactions);
            model.addAttribute("atmLocation", session.getAttribute("atmLocation"));
            return "transaction-history";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return "redirect:/dashboard";
        }
    }

    @GetMapping("/cardless-withdrawal")
    public String showCardlessPage(HttpSession session, Model model) {
        try {
            Account account = (Account) session.getAttribute("account");
            if (account == null) {
                return "redirect:/";
            }
            
            List<com.atm.entity.ATM> activeATMs = atmService.getActiveATMs();
            model.addAttribute("activeATMs", activeATMs);
            model.addAttribute("account", account);
            model.addAttribute("atmLocation", session.getAttribute("atmLocation"));
            
            return "cardless-withdrawal";
        } catch (Exception e) {
            model.addAttribute("error", "Failed to load cardless withdrawal");
            return "redirect:/dashboard";
        }
    }

    @PostMapping("/generate-otp")
    @ResponseBody
    public Map<String, Object> generateOTP(@RequestParam String atmId, HttpSession session) {
        Map<String, Object> response = new HashMap<>();
        try {
            Account account = (Account) session.getAttribute("account");
            if (account == null) {
                response.put("success", false);
                response.put("error", "Session expired");
                return response;
            }

            String otp = String.format("%06d", (int)(Math.random() * 1000000));
            
            response.put("success", true);
            response.put("message", "OTP generated successfully");
            response.put("otp", otp);
            
        } catch (Exception e) {
            response.put("success", false);
            response.put("error", e.getMessage());
        }
        return response;
    }

    @PostMapping("/process-cardless")
    public String processCardlessWithdrawal(@RequestParam String otp,
                                          @RequestParam String atmId,
                                          @RequestParam BigDecimal amount,
                                          HttpSession session,
                                          RedirectAttributes redirectAttributes) {
        try {
            Account account = (Account) session.getAttribute("account");
            if (account == null) {
                return "redirect:/";
            }

            Map<String, Object> result = atmService.withdraw(account.getAccountNumber(), amount, Integer.parseInt(atmId));

            if (Boolean.TRUE.equals(result.get("success"))) {
                Optional<Account> updatedAccount = atmService.getAccount(account.getAccountNumber());
                updatedAccount.ifPresent(acc -> session.setAttribute("account", acc));
                
                redirectAttributes.addFlashAttribute("success", "Cardless withdrawal successful! ₹" + amount + " dispensed.");
            } else {
                redirectAttributes.addFlashAttribute("error", "Cardless withdrawal failed: " + result.get("error"));
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/dashboard";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session, RedirectAttributes redirectAttributes) {
        session.invalidate();
        redirectAttributes.addFlashAttribute("message", "You have been logged out successfully.");
        return "redirect:/";
    }
}