package com.techelevator.tebucks.dao;

import com.techelevator.tebucks.exception.DaoException;
import com.techelevator.tebucks.model.*;
import com.techelevator.tebucks.service.LogService;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.jdbc.CannotGetJdbcConnectionException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class JdbcTransferDao implements TransferDao{

    private JdbcTemplate jdbcTemplate;
    private LogService logService = new LogService();

    public JdbcTransferDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate=jdbcTemplate;
    }

    @Override
    public Transfer getTransferById(int id){
        Transfer transfer = null;
        String sql = "Select transfer_id,transfer_type,transfer_status,user_from,user_to,amount" +
                " from transfers where transfer_id =? ";
        try{
            SqlRowSet results = jdbcTemplate.queryForRowSet(sql,id);
            if (results.next()){
                transfer = mapRowToTransfer(results);
            }
        }catch (Exception e){
            throw new DaoException("oops");
        }
        return transfer;
    }

    @Override
    public List<Transfer> getTransfersByAccount(Account account) {
        List<Transfer> output = new ArrayList<>();
        String sql = "SELECT * FROM transfers WHERE user_from = (SELECT user_id FROM account WHERE account_id = ?)";
        try {
            SqlRowSet results = jdbcTemplate.queryForRowSet(sql, account.getAccountId());
            while (results.next()) {
                output.add(mapRowToTransfer(results));
            }
        } catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        }
        return output;
    }

    @Override
    public Transfer createTransfer(NewTransferDto newTransferDto){
        JdbcAccountDao accountDao = new JdbcAccountDao(jdbcTemplate);
        JdbcUserDao userDao = new JdbcUserDao(jdbcTemplate);
        Account sender = accountDao.getAccountByUserId(newTransferDto.getUserFrom());
        Account receiver = accountDao.getAccountByUserId(newTransferDto.getUserTo());
        double senderBalance = sender.getBalance().doubleValue();
        double transferAmount = newTransferDto.getAmount().doubleValue();
        String initialStatus = null;
        Transfer newTransfer = null;

        LogDto log = new LogDto();

        try {
            if (newTransferDto.getTransferType().equals("Send")) {
                //cant send more than your balance
                if (senderBalance >= transferAmount) {
                    //cant send 0 or negative
                    if (transferAmount > 0) {
                        //cant send money to self
                        if (sender.getUserId() != receiver.getUserId()) {
                            if (transferAmount >= 1000) {
                                Log log1 = logService.addLog("Transfer at or over $1000", userDao.getUserById(sender.getUserId()).getUsername(),
                                        userDao.getUserById(receiver.getUserId()).getUsername(), transferAmount);
                                System.out.println(log1.toString());
                            }
                            //initial status of "Approved"
                            initialStatus = "Approved";
                            String sql = "Insert into transfers (transfer_type,user_from,user_to,amount,transfer_status) " +
                                    "values(?,?,?,?,?) returning transfer_id;";
                            try {
                                int newTransferId = jdbcTemplate.queryForObject(sql, int.class,
                                        newTransferDto.getTransferType(), newTransferDto.getUserFrom(), newTransferDto.getUserTo(),
                                        newTransferDto.getAmount(), initialStatus);
                                newTransfer = getTransferById(newTransferId);
                            } catch (CannotGetJdbcConnectionException e) {
                                throw new DaoException("unable to connect to database", e);
                            } catch (DataIntegrityViolationException e) {
                                throw new DaoException("Data integrity violation", e);
                            }
                            //increase receivers balance
                            accountDao.updateBalance(receiver.getBalance().add(newTransferDto.getAmount()), receiver.getAccountId());
                            //decrease senders balance
                            accountDao.updateBalance(sender.getBalance().subtract(newTransferDto.getAmount()), sender.getAccountId());
                        } else {
                            throw new DaoException("Money can't be sent to yourself.");
                        }
                    } else {
                        throw new DaoException("Amount must be greater than zero.");
                    }
                } else {
                    Log log1 = logService.addLog("Overdraft Attempt", userDao.getUserById(sender.getUserId()).getUsername(),
                            userDao.getUserById(receiver.getUserId()).getUsername(), transferAmount);
                    System.out.println(log1.toString());
                    throw new DaoException("Overdraft not allowed");
                }
            } else if (newTransferDto.getTransferType().equals("Request")) {
                // Logan Recent Edit :
                //cant request from self
                if (newTransferDto.getUserTo() != newTransferDto.getUserFrom()) {
                    //cant request zero or negative
                    if (transferAmount > 0.00) {
                        //initial status of "Pending"
                        initialStatus = "Pending";
                        String sql = "Insert into transfers (transfer_type,user_from,user_to,amount,transfer_status)" +
                                "values (?,?,?,?,?) returning transfer_id;";
                        //no balance changes until request is approved
                        try {
                            int newTransferId = jdbcTemplate.queryForObject(sql, int.class,
                                    newTransferDto.getTransferType(), newTransferDto.getUserFrom(),
                                    newTransferDto.getUserTo(), newTransferDto.getAmount(),
                                    initialStatus);
                            newTransfer = getTransferById(newTransferId);
                        } catch (CannotGetJdbcConnectionException e) {
                            throw new DaoException("unable to connect to database");
                        } catch (DataIntegrityViolationException e) {
                            throw new DaoException("Data integrity violation", e);
                        }
                        //probably should happen in updateStatus?
                    } else {
                        throw new DaoException("Amount must be greater than zero.");
                    }
                } else {
                    throw new DaoException("Can't request money from self.");
                }
            }
        } catch (Exception e) {
            throw new DaoException(e.getMessage(), e);
        }

        return newTransfer;
    }
//logan Recent edit
    @Override
    public Transfer updateStatus(TransferStatusUpdateDto updateStatus, int id){
        JdbcAccountDao accountDao = new JdbcAccountDao(jdbcTemplate);
        JdbcUserDao userDao = new JdbcUserDao(jdbcTemplate);
        Transfer existingTransfer = getTransferById(id);
        Transfer updatedTransfer = null;
        Account sender = accountDao.getAccountByUserId(existingTransfer.getUserFrom().getId());
        Account receiver = accountDao.getAccountByUserId(existingTransfer.getUserTo().getId());
        double senderBalance = sender.getBalance().doubleValue();
        double transferAmount = existingTransfer.getAmount().doubleValue();
        String sql = "update transfers set transfer_status = ? " +
                "where transfer_id = ?;";
        try {
            if ("Approved".equals(updateStatus.getTransferStatus())){
                if (senderBalance >= transferAmount) {
                    if (transferAmount >= 1000) {
                        Log log1 = logService.addLog("Transfer at or over $1000", userDao.getUserById(sender.getUserId()).getUsername(),
                                userDao.getUserById(receiver.getUserId()).getUsername(), transferAmount);
                        System.out.println(log1.toString());
                    }
                    accountDao.updateBalance(receiver.getBalance().add(existingTransfer.getAmount()), receiver.getAccountId());
                    accountDao.updateBalance(sender.getBalance().subtract(existingTransfer.getAmount()), sender.getAccountId());
                } else {
                    Log log1 = logService.addLog("Overdraft attempt", userDao.getUserById(sender.getUserId()).getUsername(),
                            userDao.getUserById(receiver.getUserId()).getUsername(), transferAmount);
                    System.out.println(log1.toString());
                    throw new DaoException("Insufficient funds");
                }
            }

            int numberOfRows = jdbcTemplate.update(sql, updateStatus.getTransferStatus(), id);
            if (numberOfRows == 0) {
                throw new DaoException("nothing to see here");
            }

            updatedTransfer = getTransferById(id);

        }catch (CannotGetJdbcConnectionException e){
            throw new DaoException("unable to connect to database", e);
        }catch (DataIntegrityViolationException e) {
            throw new DaoException("data integrity violation", e);
        }catch (Exception e){
            throw new DaoException(e.getMessage(),e);
        }
        return updatedTransfer;
    }


    private Transfer mapRowToTransfer(SqlRowSet result) {
        Transfer transfer = new Transfer();
        JdbcUserDao userDao = new JdbcUserDao(jdbcTemplate);
        transfer.setTransferId(result.getInt("transfer_id"));
        transfer.setTransferType(result.getString("transfer_type"));
        transfer.setTransferStatus(result.getString("transfer_status"));
        transfer.setUserFrom(userDao.getUserById(result.getInt("user_from")));
        transfer.setUserTo(userDao.getUserById(result.getInt("user_to")));
        transfer.setAmount(result.getBigDecimal("amount"));
        return transfer;
    }

}
