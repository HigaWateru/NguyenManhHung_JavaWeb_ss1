package org.example;

public interface AccountRepo {
    double getBalance(String username);
    void deductBalance(String username, double amount);
}