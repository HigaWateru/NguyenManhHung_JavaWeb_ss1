package org.example;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class AccountManagement {
    List<Account> accountList = new ArrayList<>(
            Arrays.asList(
                    new Account("nva", 20000)
            )
    );
    public void checkBalance(String username, double balance) {
        if(username == null || username.isEmpty()) {
            System.err.println("Error: ");
            return;
        }

        boolean isExist = accountList.stream().anyMatch(account -> account.getUsername().equals(username));
        if(!isExist) {
            System.err.println("Error: ");
            return;
        }

        Account account = accountList.stream().filter(acc -> acc.getUsername().equals(username)).findFirst().orElse(null);
        if(account != null) {
            if(account.getBalance() < 0) {
                System.out.println("Khong du so dw");
                return;
            }

            if(account < 5000){
                if()
            }

        }
    }
}
