package com.techelevator.tebucks.dao;

import com.techelevator.tebucks.exception.DaoException;
import com.techelevator.tebucks.model.Account;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.jdbc.CannotGetJdbcConnectionException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class JdbcAccountDao implements AccountDao{

    private final JdbcTemplate jdbcTemplate;

    public JdbcAccountDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Account getAccountById(int userId){
        Account output = null;
        String sql = "SELECT * FROM account WHERE user_id = ?";
        try {
            SqlRowSet results = jdbcTemplate.queryForRowSet(sql, userId);
            if (results.next()) {
                output = mapRowToAccount(results);
            }
        } catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        }
        return output;
    }

    public Account getAccountByUsername(String username) {
        Account output = null;
        String sql = "SELECT * FROM account WHERE user_id = (SELECT user_id FROM tebucks_user WHERE username = ?);";

        try {
            SqlRowSet results = jdbcTemplate.queryForRowSet(sql, username);
            if (results.next()) {
                output = mapRowToAccount(results);
            }
        } catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        }
        return output;
    }
    //Logan recent addition
    public Account getAccountByUserId(int userId) {
        Account account = null;
        String sql = "Select account_id,user_id,balance from account where user_id=?;";
        try {
            SqlRowSet results = jdbcTemplate.queryForRowSet(sql,userId);
            if (results.next()) {
                account = mapRowToAccount(results);
            }
        }catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        }
        return account;
    }

    public Account createAccount(int newUserId) {
        Account account = null;
        String sqlAccountCreate = "insert into account (user_id,balance) " +
                "values (?,?) returning account_id";
        int newAccountId = jdbcTemplate.queryForObject(sqlAccountCreate,int.class, newUserId, 1000.00);
        account = getAccountById(newAccountId);
        return account;
    }

    public Account updateBalance(BigDecimal newBalance, int id) {
        Account output = null;
        String sql = "update account set balance = ? where account_id = ?;";
        try {
            int numRows = jdbcTemplate.update(sql, newBalance, id);
            if (numRows == 0) {
                throw new DaoException("No rows updated");
            } else {
                output = getAccountById(id);
            }
        } catch (CannotGetJdbcConnectionException e){
            throw new DaoException("unable to connect to database", e);
        } catch (DataIntegrityViolationException e) {
            throw new DaoException("data integrity violation", e);
        }
        return output;
    }

    private Account mapRowToAccount(SqlRowSet rs) {
        Account account = new Account();
        account.setAccountId(rs.getInt("account_id"));
        account.setBalance(new BigDecimal(rs.getString("balance")));
        account.setUserId(rs.getInt("user_id"));
        return account;
    }
}
