package com.techelevator.tebucks.dao;

import com.techelevator.tebucks.exception.DaoException;
import com.techelevator.tebucks.model.Account;
import org.springframework.jdbc.CannotGetJdbcConnectionException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;

import java.math.BigDecimal;

public class JdbcAccountDao implements AccountDao{
    JdbcTemplate jdbcTemplate;


    public Account getAccountById(int userId){
        Account accountId = null;
        String sql = "SELECT user_id FROM account WHERE user_id = ?";
        try {
            SqlRowSet results = jdbcTemplate.queryForRowSet(sql, userId);
            if (results.next()) {
                accountId = mapRowToAccount(results);
            }
        } catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        }
        return accountId;
    }

    public Account createAccount(int newUserId) {
        Account account = null;
        String sqlAccountCreate = "insert into account (user_id,balance) " +
                "values (?,?)";
        int newAccountId = jdbcTemplate.queryForObject(sqlAccountCreate,int.class, newUserId, 1000.00);
        //set account as new one
        account = getAccountById(newAccountId);
        return account;
    }

    private Account mapRowToAccount(SqlRowSet rs) {
        Account account = new Account();
        account.setAccountId(rs.getInt("account_id"));
        account.setBalance(new BigDecimal(rs.getString("balance")));
        account.setUserId(account.getUserId());
        return account;
    }
}
