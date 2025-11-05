package com.techelevator.tebucks.model;

import java.math.BigDecimal;

/*
    "accountId" : "An integer holding the account id",
    "userId" : "An integer holding the user's id",
    "balance" : "A floating point value holding the account balance"
 */
public class Account {
    private int accountId;
    private int userId;
    private BigDecimal Balance;

    public int getAccountId() {
        return accountId;
    }

    public void setAccountId(int accountId) {
        this.accountId = accountId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public BigDecimal getBalance() {
        return Balance;
    }

    public void setBalance(BigDecimal balance) {
        Balance = balance;
    }
}
