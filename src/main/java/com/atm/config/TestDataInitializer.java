package com.atm.config;

import com.atm.entity.*;
import com.atm.repository.*;
import com.atm.util.PasswordHasher;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Arrays;

@Component
@Profile("dev")
public class TestDataInitializer implements CommandLineRunner {

    @Autowired private UserRepository userRepository;
    @Autowired private AccountRepository accountRepository;
    @Autowired private ATMRepository atmRepository;
    @Autowired private CashInventoryRepository cashInventoryRepository;

    @Override
    public void run(String... args) throws Exception {
        // Create test users matching your database
        createTestUsersAndAccounts();
    }

    private void createTestUsersAndAccounts() {
        if (userRepository.count() == 0) {
            // Create users matching your existing database
            User user1 = new User("alice01", 
                "ad10f560c417a07e727122cf29487faf53284be53ec2d999aa2518ed3449f099", 
                "Alice Johnson", "8530610819", "alice@example.com");
            User user2 = new User("bob02", 
                "7b4c76c0710ffa59cf3423f48c7d744626d7edd1770c39e4dc508b9203b13b27", 
                "Bob Williams", "9876501234", "bob@example.com");
            
            userRepository.saveAll(Arrays.asList(user1, user2));

            // Create accounts matching your database
            Account acc1 = new Account(user1, "12345", 
                "ad10f560c417a07e727122cf29487faf53284be53ec2d999aa2518ed3449f099", 
                "savings", new BigDecimal("11900.00"));
            Account acc2 = new Account(user2, "67890", 
                "7b4c76c0710ffa59cf3423f48c7d744626d7edd1770c39e4dc508b9203b13b27", 
                "checking", new BigDecimal("3000.00"));
            
            accountRepository.saveAll(Arrays.asList(acc1, acc2));
        }
    }
}