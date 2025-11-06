package com.techelevator.tebucks.controller;

import com.techelevator.tebucks.dao.JdbcTransferDao;
import com.techelevator.tebucks.dao.TransferDao;
import com.techelevator.tebucks.model.NewTransferDto;
import com.techelevator.tebucks.model.Transfer;
import com.techelevator.tebucks.model.TransferStatusUpdateDto;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;

import javax.sql.DataSource;

@RestController
@RequestMapping("/api/transfers")
public class TransferController {

    private TransferDao transferDao;

    public TransferController(TransferDao transferDao) {
        this.transferDao = transferDao;
    }

    @RequestMapping(path = "/{id}", method = RequestMethod.GET)
    public Transfer get(@PathVariable int id) {
        //TODO: create in transfer dao
        Transfer transfer = new Transfer();
        transfer.setTransferId(id);
        //return transferDao.getTransferById(id);
        return transfer;
    }

    @RequestMapping(method = RequestMethod.POST)
    public Transfer create(@RequestBody NewTransferDto newTransfer) {
        //TODO: create in transfer dao
        //return transferDao.createTransfer(newTransfer);
        return null;
    }

    @RequestMapping(path = "/{id}/status", method = RequestMethod.PUT)
    public Transfer update(@RequestBody TransferStatusUpdateDto statusUpdate, @PathVariable int id) {
        //TODO: create in transfer dao
        //return transferDao.updateStatus(statusUpdate, id);
        return null;
    }
}
