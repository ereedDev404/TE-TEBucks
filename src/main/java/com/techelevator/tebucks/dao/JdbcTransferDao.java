package com.techelevator.tebucks.dao;

import com.techelevator.tebucks.exception.DaoException;
import com.techelevator.tebucks.model.NewTransferDto;
import com.techelevator.tebucks.model.Transfer;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.jdbc.CannotGetJdbcConnectionException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;
import org.springframework.stereotype.Component;

@Component
public class JdbcTransferDao implements TransferDao{

    private JdbcTemplate jdbcTemplate;

    public JdbcTransferDao(JdbcTemplate jdbcTemplate){this.jdbcTemplate=jdbcTemplate;}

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
    public Transfer createTransfer(NewTransferDto newTransferDto){
        Transfer newTransfer = null;
        String sql = "Insert into transfers (transfer_type,user_from,user_to,amount" +
                "values(?,?,?,?) returning transfer_id;";
        try {
            int newTransferId = jdbcTemplate.queryForObject(sql,int.class,
                    newTransfer.getTransferType(), newTransfer.getUserFrom(), newTransfer.getUserTo(),
                    newTransfer.getAmount());
             newTransfer = getTransferById(newTransferId);
        }catch (CannotGetJdbcConnectionException e){
            throw new DaoException("unable to connect to database", e);
        }catch (DataIntegrityViolationException e){
            throw new DaoException("Data integrity violation", e);
        }catch (Exception e){
            throw new DaoException("create() not implemented");
        }
        return newTransfer;
    }

    @Override
    public Transfer update(int id){
        Transfer updatedTransfer = null;
        String sql = "update transfers set transfer_status = ? " +
                "where transfer_id = ?;";
    try {
        int numberOfRows = jdbcTemplate.update(sql, updatedTransfer.getTransferStatus());

        if (numberOfRows == 0) {
            throw new DaoException("nothing to see here");
        } else {
            updatedTransfer = getTransferById(id);
        }
    }catch (CannotGetJdbcConnectionException e){
        throw new DaoException("unable to connect to database", e);
    }catch (DataIntegrityViolationException e) {
        throw new DaoException("data integrity violation", e);
    }catch (Exception e){
        throw new DaoException("error updating Tranfer",e);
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
