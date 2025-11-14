package com.atm.config;

import com.atm.entity.*;
import com.atm.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Arrays;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired private UserRepository userRepository;
    @Autowired private AccountRepository accountRepository;
    @Autowired private ATMRepository atmRepository;
    @Autowired private CashInventoryRepository cashInventoryRepository;

    @Override
    public void run(String... args) throws Exception {
        initializeSampleData();
    }

    private void initializeSampleData() {
        // Initialize ATMs if not exists
        if (atmRepository.count() == 0) {
            ATM atm1 = new ATM("MG Road Branch", new BigDecimal("200000.00"), ATM.ATMStatus.ACTIVE);
            ATM atm2 = new ATM("Brigade Road Branch", new BigDecimal("150000.00"), ATM.ATMStatus.MAINTENANCE);
            atmRepository.saveAll(Arrays.asList(atm1, atm2));

            // Initialize cash inventory
            initializeCashInventory(atm1, new int[]{2000, 500, 200, 100}, new int[]{50, 100, 300, 500});
            initializeCashInventory(atm2, new int[]{2000, 500, 200, 100}, new int[]{20, 50, 0, 250});
        }
    }

    private void initializeCashInventory(ATM atm, int[] denominations, int[] quantities) {
        for (int i = 0; i < denominations.length; i++) {
            CashInventory inventory = new CashInventory(atm, denominations[i], quantities[i]);
            cashInventoryRepository.save(inventory);
        }
    }
}