package com.techelevator.tebucks.dao;

import com.techelevator.tebucks.model.Account;
import org.springframework.jdbc.support.rowset.SqlRowSet;

public interface AccountDao {
    Account getAccountById(int id);

    Account getAccountByUsername(String username);

    Account createAccount(int newUserId);
}
